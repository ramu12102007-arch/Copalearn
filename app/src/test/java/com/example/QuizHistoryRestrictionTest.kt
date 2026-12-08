package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToNode
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.LanguagePreferences
import com.example.lesson.data.LessonRepository
import com.example.lesson.db.AppSettingEntity
import com.example.lesson.db.LessonDatabase
import com.example.lesson.db.LessonProgressRepository
import com.example.lesson.db.TestAttemptEntity
import com.example.lesson.model.AppLanguage
import com.example.lesson.ui.ChapterOverviewScreen
import com.example.quiz.data.MainQuizRepository
import com.example.quiz.model.MainQuizAttemptRecord
import com.example.quiz.model.MainQuizSelectionResult
import com.example.quiz.model.MainQuizType
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.theme.CopaLearnTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.File
import kotlin.random.Random

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w411dp-h891dp-xxhdpi")
class QuizHistoryRestrictionTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `only Full COPA Mock Test attempts are saved and retained after restart while Lesson and Practical quiz history are ignored`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val dbFile = File(context.cacheDir, "test_mock_only_history_${System.nanoTime()}.db")
        dbFile.delete()

        try {
            val db1 = Room.databaseBuilder(context, LessonDatabase::class.java, dbFile.absolutePath)
                .allowMainThreadQueries()
                .build()
            val repo1 = MainQuizRepository(db1.lessonDao())

            val lessonQs = (repo1.selectQuestionsForMainQuiz(MainQuizType.LESSON_QUIZ, random = Random(1))
                as MainQuizSelectionResult.Success).questions
            val practicalQs = (repo1.selectQuestionsForMainQuiz(MainQuizType.PRACTICAL_QUIZ, random = Random(2))
                as MainQuizSelectionResult.Success).questions
            val mockQs = (repo1.selectQuestionsForMainQuiz(MainQuizType.FULL_MOCK_TEST, random = Random(3))
                as MainQuizSelectionResult.Success).questions

            val lessonEval = repo1.evaluateSubmission(MainQuizType.LESSON_QUIZ, lessonQs, mapOf(0 to lessonQs[0].correctOptionIndex), 120L)
            val practicalEval = repo1.evaluateSubmission(MainQuizType.PRACTICAL_QUIZ, practicalQs, mapOf(0 to practicalQs[0].correctOptionIndex), 130L)

            val mockAnswers = mutableMapOf<Int, Int>()
            for (i in 0 until 65) mockAnswers[i] = mockQs[i].correctOptionIndex
            for (i in 65 until 80) mockAnswers[i] = (mockQs[i].correctOptionIndex + 1) % 4
            val mockEval = repo1.evaluateSubmission(
                quizType = MainQuizType.FULL_MOCK_TEST,
                questions = mockQs,
                selectedAnswers = mockAnswers,
                timeTakenSeconds = 425L,
                timestamp = 1_760_000_000_000L
            )

            // Attempt to save all three types
            repo1.saveAttemptRecord(lessonEval.attemptRecord)
            repo1.saveAttemptRecord(practicalEval.attemptRecord)
            repo1.saveAttemptRecord(mockEval.attemptRecord)

            // Seed legacy keys and ensure cleanup clears them without touching Full Mock Test history
            db1.lessonDao().saveSetting(AppSettingEntity(MainQuizRepository.KEY_ATTEMPTS_LESSON, "[{\"id\":1}]"))
            db1.lessonDao().saveSetting(AppSettingEntity(MainQuizRepository.KEY_ATTEMPTS_PRACTICAL, "[{\"id\":2}]"))
            repo1.clearNonMockAttemptHistory()

            assertTrue("Lesson Quiz history must be empty", repo1.getAttemptHistoryDirect(MainQuizType.LESSON_QUIZ).isEmpty())
            assertTrue("Practical Quiz history must be empty", repo1.getAttemptHistoryDirect(MainQuizType.PRACTICAL_QUIZ).isEmpty())
            assertTrue("Lesson Quiz observed history must be empty", repo1.observeAttemptHistory(MainQuizType.LESSON_QUIZ).first().isEmpty())
            assertTrue("Practical Quiz observed history must be empty", repo1.observeAttemptHistory(MainQuizType.PRACTICAL_QUIZ).first().isEmpty())

            db1.close()

            // Simulate App Restart
            val db2 = Room.databaseBuilder(context, LessonDatabase::class.java, dbFile.absolutePath)
                .allowMainThreadQueries()
                .build()
            val repo2 = MainQuizRepository(db2.lessonDao())

            val mockHistoryAfterRestart = repo2.getAttemptHistoryDirect(MainQuizType.FULL_MOCK_TEST)
            assertEquals("Full COPA Mock Test history must persist after restart", 1, mockHistoryAfterRestart.size)
            val saved = mockHistoryAfterRestart[0]
            assertEquals(MainQuizType.FULL_MOCK_TEST, saved.quizType)
            assertEquals(100, saved.totalQuestions)
            assertEquals(80, saved.attemptedQuestions)
            assertEquals(65, saved.correctAnswers)
            assertEquals(15, saved.wrongAnswers)
            assertEquals(20, saved.unattemptedQuestions)
            assertEquals(65.0f, saved.percentage, 0.01f)
            assertEquals(60, saved.passingMarks)
            assertTrue(saved.passed)
            assertEquals(425L, saved.timeTakenSeconds)
            assertEquals(1_760_000_000_000L, saved.timestamp)

            assertTrue(repo2.getAttemptHistoryDirect(MainQuizType.LESSON_QUIZ).isEmpty())
            assertTrue(repo2.getAttemptHistoryDirect(MainQuizType.PRACTICAL_QUIZ).isEmpty())
            db2.close()
        } finally {
            dbFile.delete()
        }
    }

    @Test
    fun `ProgressScreen displays only Full COPA Mock Test history and never Lesson or Practical chapter quiz history while keeping chapter progress`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        runBlocking {
            val db = LessonDatabase.getInstance(context)
            val dao = db.lessonDao()
            val lessonRepo = LessonProgressRepository(dao, LanguagePreferences.getInstance(context))
            val mainQuizRepo = MainQuizRepository(dao)

            // Seed Lesson topic progress & chapter completion + a legacy practical chapter attempt
            lessonRepo.markTopicCompleted(1, "ch1_topic_1")
            lessonRepo.saveTestAttempt(chapterId = 1, score = 14, totalQuestions = 15, percentage = 93.3f, passed = true)
            dao.saveTestAttempt(TestAttemptEntity(chapterId = 101, score = 10, totalQuestions = 12, percentage = 83.3f, passed = true))

            // Seed exactly one Full COPA Mock Test attempt
            dao.saveSetting(AppSettingEntity(MainQuizRepository.KEY_ATTEMPTS_MOCK, ""))
            mainQuizRepo.saveAttemptRecord(
                MainQuizAttemptRecord(
                    id = 1_760_000_000_000L,
                    quizType = MainQuizType.FULL_MOCK_TEST,
                    totalQuestions = 100,
                    attemptedQuestions = 85,
                    unattemptedQuestions = 15,
                    correctAnswers = 72,
                    wrongAnswers = 13,
                    percentage = 72.0f,
                    passed = true,
                    timeTakenSeconds = 512L,
                    timestamp = 1_760_000_000_000L,
                    passingMarks = 60
                )
            )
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

        // Chapter progress is preserved
        composeTestRule.onNodeWithTag("chapter1_progress_card").assertIsDisplayed()

        // Scroll to Full COPA Mock Test History section and verify full details
        composeTestRule.onNodeWithTag("progress_lazy_column")
            .performScrollToNode(hasTestTag("progress_mock_history_header"))
        composeTestRule.onNodeWithTag("progress_mock_history_header").assertIsDisplayed()
        composeTestRule.onNodeWithTag("progress_lazy_column")
            .performScrollToNode(hasTestTag("full_mock_history_card_1"))
        composeTestRule.onNodeWithTag("full_mock_history_card_1").assertIsDisplayed()
        composeTestRule.onNodeWithText("Full COPA Mock Test #1", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("72/100 (72%)", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("60/100 (60%)", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("Time Taken: 08:32", substring = true).assertIsDisplayed()

        // Lesson Ch and Practical Ch quiz history MUST NEVER appear
        assertTrue(composeTestRule.onAllNodesWithText("Lesson Ch 1", substring = true).fetchSemanticsNodes().isEmpty())
        assertTrue(composeTestRule.onAllNodesWithText("Practical Ch 1", substring = true).fetchSemanticsNodes().isEmpty())
    }

    @Test
    fun `QuizScreen shows Full COPA Mock Test history only and no attempt history on Lesson or Practical quiz cards`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        runBlocking {
            val db = LessonDatabase.getInstance(context)
            val dao = db.lessonDao()
            val mainQuizRepo = MainQuizRepository(dao)

            dao.saveSetting(AppSettingEntity(MainQuizRepository.KEY_ATTEMPTS_MOCK, ""))
            mainQuizRepo.saveAttemptRecord(
                MainQuizAttemptRecord(
                    id = 1_760_000_001_000L,
                    quizType = MainQuizType.FULL_MOCK_TEST,
                    totalQuestions = 100,
                    attemptedQuestions = 75,
                    unattemptedQuestions = 25,
                    correctAnswers = 55,
                    wrongAnswers = 20,
                    percentage = 55.0f,
                    passed = false,
                    timeTakenSeconds = 305L,
                    timestamp = 1_760_000_001_000L,
                    passingMarks = 60
                )
            )
        }

        composeTestRule.setContent {
            CopaLearnTheme {
                QuizScreen(
                    currentLanguage = AppLanguage.ENGLISH,
                    onBackClick = {},
                    onNavigateSection = {},
                    onStartQuiz = {}
                )
            }
        }
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithText("Mock Test Attempts: 1").assertIsDisplayed()
        composeTestRule.onNodeWithTag("main_quiz_sections_list")
            .performScrollToNode(hasTestTag("full_mock_history_card_1"))
        composeTestRule.onNodeWithTag("full_mock_history_card_1").assertIsDisplayed()
        composeTestRule.onNodeWithText("Full COPA Mock Test #1").assertIsDisplayed()
        composeTestRule.onNodeWithText("55/100 (55%)").assertIsDisplayed()
        composeTestRule.onNodeWithText("FAIL").assertIsDisplayed()
        composeTestRule.onNodeWithText("Time Taken: 05:05").assertIsDisplayed()
    }

    @Test
    fun `ChapterOverviewScreen never shows Last Attempt quiz history banner`() {
        val chapter1 = LessonRepository.getChapterById(1)!!
        val dummyAttempt = TestAttemptEntity(
            chapterId = 1,
            score = 14,
            totalQuestions = 15,
            percentage = 93.3f,
            passed = true
        )

        composeTestRule.setContent {
            CopaLearnTheme {
                ChapterOverviewScreen(
                    chapter = chapter1,
                    currentLanguage = AppLanguage.ENGLISH,
                    completedTopics = emptyList(),
                    latestTestAttempt = dummyAttempt,
                    onLanguageChange = {},
                    onTopicClick = {},
                    onStartTest = {},
                    onBackClick = {}
                )
            }
        }
        composeTestRule.waitForIdle()

        assertTrue(
            "ChapterOverviewScreen must not display Last Attempt quiz history",
            composeTestRule.onAllNodesWithText("Last Attempt", substring = true).fetchSemanticsNodes().isEmpty()
        )
    }
}
