package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToNode
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.LanguagePreferences
import com.example.lesson.db.AppSettingEntity
import com.example.lesson.db.LessonDatabase
import com.example.lesson.db.LessonProgressRepository
import com.example.lesson.db.TestAttemptEntity
import com.example.lesson.model.AppLanguage
import com.example.practical.data.PracticalProgressRepository
import com.example.ui.screens.ProgressScreen
import com.example.ui.theme.CopaLearnTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.File

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w411dp-h891dp-xxhdpi")
class PracticalProgressTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `practical progress starts at zero and updates independently from lesson progress across restart`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val dbFile = File(context.cacheDir, "test_practical_progress_${System.nanoTime()}.db")
        dbFile.delete()

        try {
            val db1 = Room.databaseBuilder(context, LessonDatabase::class.java, dbFile.absolutePath)
                .allowMainThreadQueries()
                .build()
            val practicalRepo1 = PracticalProgressRepository(db1.lessonDao())
            val lessonRepo1 = LessonProgressRepository(db1.lessonDao(), LanguagePreferences.getInstance(context))

            // 1. Fresh state: 0 completed, 11 incomplete, 0%, no fake progress
            val initial = practicalRepo1.observePracticalProgress().first()
            assertEquals(11, initial.totalChapters)
            assertEquals(0, initial.completedChapters)
            assertEquals(11, initial.incompleteChapters)
            assertEquals(0, initial.completionPercentage)
            assertTrue(initial.chapterStatuses.all { !it.isCompleted && it.percentage == 0 })

            // 2. Complete Lesson Ch 1 topics & quiz -> Practical Progress must remain untouched at 0/11
            lessonRepo1.markTopicCompleted(1, "ch1_topic_1")
            lessonRepo1.saveTestAttempt(chapterId = 1, score = 14, totalQuestions = 15, percentage = 93.3f, passed = true)

            val afterLessonOnly = practicalRepo1.observePracticalProgress().first()
            assertEquals("Lesson progress must not affect Practical progress", 0, afterLessonOnly.completedChapters)
            assertEquals(11, afterLessonOnly.incompleteChapters)
            assertEquals(0, afterLessonOnly.completionPercentage)

            // 3. Complete Practical Ch 2 (2 topics) via topics + Practical Ch 5 via chapter completion
            practicalRepo1.markPracticalTopicCompleted(2, 1)
            val partialCh2 = practicalRepo1.observePracticalProgress().first()
            assertEquals("Partial topic visit should not complete chapter", 0, partialCh2.completedChapters)
            assertEquals(50, partialCh2.chapterStatuses.first { it.chapter.chapterNumber == 2 }.percentage)
            assertFalse(partialCh2.chapterStatuses.first { it.chapter.chapterNumber == 2 }.isCompleted)

            practicalRepo1.markPracticalTopicCompleted(2, 2)
            practicalRepo1.markPracticalChapterCompleted(5)

            // Also verify pre-existing passed Practical attempt (chapterId = 101) counts as Ch 1 completed
            db1.lessonDao().saveTestAttempt(
                TestAttemptEntity(chapterId = 101, score = 10, totalQuestions = 12, percentage = 83.3f, passed = true)
            )

            val afterPractical = practicalRepo1.observePracticalProgress().first()
            assertEquals(11, afterPractical.totalChapters)
            assertEquals(3, afterPractical.completedChapters)
            assertEquals(8, afterPractical.incompleteChapters)
            assertEquals((3f / 11f * 100f).toInt(), afterPractical.completionPercentage)
            assertTrue(afterPractical.chapterStatuses.first { it.chapter.chapterNumber == 1 }.isCompleted)
            assertTrue(afterPractical.chapterStatuses.first { it.chapter.chapterNumber == 2 }.isCompleted)
            assertTrue(afterPractical.chapterStatuses.first { it.chapter.chapterNumber == 5 }.isCompleted)
            assertFalse(afterPractical.chapterStatuses.first { it.chapter.chapterNumber == 3 }.isCompleted)

            // Lesson completed topics count remains strictly 1 (not polluted by Practical topics)
            assertEquals(1, lessonRepo1.allCompletedTopics.first().size)

            db1.close()

            // 4. Simulate app restart by reopening DB
            val db2 = Room.databaseBuilder(context, LessonDatabase::class.java, dbFile.absolutePath)
                .allowMainThreadQueries()
                .build()
            val practicalRepo2 = PracticalProgressRepository(db2.lessonDao())

            val persisted = practicalRepo2.observePracticalProgress().first()
            assertEquals(11, persisted.totalChapters)
            assertEquals(3, persisted.completedChapters)
            assertEquals(8, persisted.incompleteChapters)
            assertEquals(27, persisted.completionPercentage)
            db2.close()
        } finally {
            dbFile.delete()
        }
    }

    @Test
    fun `ProgressScreen displays separate Lesson Progress and Practical Progress and updates automatically`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = LessonDatabase.getInstance(context)
        val practicalRepo = PracticalProgressRepository(db.lessonDao())

        runBlocking {
            // Reset Practical progress settings for deterministic assertion
            db.lessonDao().saveSetting(AppSettingEntity(PracticalProgressRepository.KEY_PRACTICAL_COMPLETED_TOPICS, ""))
            db.lessonDao().saveSetting(AppSettingEntity(PracticalProgressRepository.KEY_PRACTICAL_COMPLETED_CHAPTERS, ""))
            // Mark 2 Practical chapters complete: Ch 2 (2 topics) and Ch 10 (2 topics)
            practicalRepo.markPracticalTopicCompleted(2, 1)
            practicalRepo.markPracticalTopicCompleted(2, 2)
            practicalRepo.markPracticalChapterCompleted(10)
        }

        composeTestRule.setContent {
            CopaLearnTheme {
                ProgressScreen(
                    currentLanguage = AppLanguage.ENGLISH,
                    onBackClick = {},
                    onOpenLessonSection = {}
                )
            }
        }
        composeTestRule.waitForIdle()

        // Verify removed top summary cards (Overall Progress, Performance Summary, Practical Progress card) are completely absent
        assertTrue(composeTestRule.onAllNodesWithText("Overall Progress", substring = true).fetchSemanticsNodes().isEmpty())
        assertTrue(composeTestRule.onAllNodesWithText("Keep Going!", substring = true).fetchSemanticsNodes().isEmpty())
        assertTrue(composeTestRule.onAllNodesWithText("Performance Summary", substring = true).fetchSemanticsNodes().isEmpty())
        assertTrue(composeTestRule.onAllNodesWithText("Completed Lessons", substring = true).fetchSemanticsNodes().isEmpty())
        assertTrue(composeTestRule.onAllNodesWithText("Mock Pass Rate", substring = true).fetchSemanticsNodes().isEmpty())
        assertTrue(composeTestRule.onAllNodesWithText("Total Chapters", substring = true).fetchSemanticsNodes().isEmpty())
        assertTrue(composeTestRule.onAllNodesWithTag("practical_progress_summary_card").fetchSemanticsNodes().isEmpty())

        // Verify Lesson chapter progress remains intact
        composeTestRule.onNodeWithTag("progress_lazy_column")
            .performScrollToNode(hasTestTag("chapter1_progress_card"))
        composeTestRule.onNodeWithTag("chapter1_progress_card").assertIsDisplayed()

        // Scroll to chapter-wise Practical Progress section & check completed vs incomplete chapter cards
        composeTestRule.onNodeWithTag("progress_lazy_column")
            .performScrollToNode(hasTestTag("practical_chapters_section_header"))
        composeTestRule.onNodeWithTag("practical_chapters_section_header").assertIsDisplayed()

        composeTestRule.onNodeWithTag("progress_lazy_column")
            .performScrollToNode(hasTestTag("practical_chapter_2_progress_card"))
        composeTestRule.onNodeWithTag("practical_chapter_2_progress_card").assertIsDisplayed()

        composeTestRule.onNodeWithTag("progress_lazy_column")
            .performScrollToNode(hasTestTag("practical_chapter_11_progress_card"))
        composeTestRule.onNodeWithTag("practical_chapter_11_progress_card").assertIsDisplayed()

        // Complete Practical Ch 11 live and confirm automatic reactive UI update
        runBlocking {
            practicalRepo.markPracticalChapterCompleted(11)
        }
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Practical 11 - Manage Graphic Elements", substring = true).assertIsDisplayed()
    }
}
