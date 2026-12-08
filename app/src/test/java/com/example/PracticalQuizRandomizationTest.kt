package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.LanguagePreferences
import com.example.lesson.data.Chapter1Questions
import com.example.lesson.db.LessonDatabase
import com.example.lesson.db.LessonProgressRepository
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.LocalizedText
import com.example.practical.data.PracticalChapter1Data
import com.example.practical.data.PracticalChapter1Quiz
import com.example.practical.data.PracticalQuizRegistry
import com.example.practical.ui.PracticalUnifiedChapterScreen
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.File

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class PracticalQuizRandomizationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private fun createInMemoryRepo(context: Context): Pair<LessonDatabase, LessonProgressRepository> {
        val db = Room.inMemoryDatabaseBuilder(context, LessonDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        val repo = LessonProgressRepository(db.lessonDao(), LanguagePreferences.getInstance(context))
        return db to repo
    }

    @Test
    fun `practical chapters with 24 questions serve non-overlapping attempts before cycle reuse`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val (db, repo) = createInMemoryRepo(context)
        try {
            val chaptersWith24 = listOf(1, 2, 7, 8)
            for (chapterNumber in chaptersWith24) {
                val bank = PracticalQuizRegistry.getQuestionBank(chapterNumber)
                val count = PracticalQuizRegistry.getQuizQuestionCount(chapterNumber)
                assertEquals("Practical Ch $chapterNumber should have 24 questions", 24, bank.size)
                assertEquals("Practical Ch $chapterNumber quiz count should be 12", 12, count)

                val attempt1 = repo.selectPracticalQuestionsForQuiz(chapterNumber, bank, count)
                val attempt2 = repo.selectPracticalQuestionsForQuiz(chapterNumber, bank, count)

                assertEquals(12, attempt1.size)
                assertEquals(12, attempt2.size)
                assertEquals("No duplicates within attempt 1 (Ch $chapterNumber)", 12, attempt1.map { it.id }.toSet().size)
                assertEquals("No duplicates within attempt 2 (Ch $chapterNumber)", 12, attempt2.map { it.id }.toSet().size)

                val ids1 = attempt1.map { it.id }.toSet()
                val ids2 = attempt2.map { it.id }.toSet()
                assertEquals(
                    "Attempt 1 and Attempt 2 in Ch $chapterNumber must have zero overlap",
                    emptySet<Int>(),
                    ids1.intersect(ids2)
                )
                assertEquals(
                    "Attempts 1 and 2 together must exhaust all 24 questions in Ch $chapterNumber",
                    bank.map { it.id }.toSet(),
                    ids1.union(ids2)
                )

                // Attempt 3: Bank exhausted -> reuses questions in newly randomized combination
                val attempt3 = repo.selectPracticalQuestionsForQuiz(chapterNumber, bank, count)
                assertEquals(12, attempt3.size)
                assertEquals("No duplicates within attempt 3 (Ch $chapterNumber)", 12, attempt3.map { it.id }.toSet().size)

                // Attempt 4: Must avoid all 12 questions shown in Attempt 3
                val attempt4 = repo.selectPracticalQuestionsForQuiz(chapterNumber, bank, count)
                assertEquals(12, attempt4.size)
                assertEquals(
                    "Attempt 4 in Ch $chapterNumber must not repeat Attempt 3 questions",
                    emptySet<Int>(),
                    attempt3.map { it.id }.toSet().intersect(attempt4.map { it.id }.toSet())
                )
            }
        } finally {
            db.close()
        }
    }

    @Test
    fun `practical chapters with 16 questions prioritize remaining unused questions across attempts`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val (db, repo) = createInMemoryRepo(context)
        try {
            val chaptersWith16 = listOf(9, 11)
            for (chapterNumber in chaptersWith16) {
                val bank = PracticalQuizRegistry.getQuestionBank(chapterNumber)
                val count = PracticalQuizRegistry.getQuizQuestionCount(chapterNumber)
                assertEquals("Practical Ch $chapterNumber should have 16 questions", 16, bank.size)
                assertEquals(12, count)

                val attempt1 = repo.selectPracticalQuestionsForQuiz(chapterNumber, bank, count)
                val ids1 = attempt1.map { it.id }.toSet()
                assertEquals(12, ids1.size)

                val remainingUnusedAfter1 = bank.map { it.id }.toSet() - ids1
                assertEquals(4, remainingUnusedAfter1.size)

                val attempt2 = repo.selectPracticalQuestionsForQuiz(chapterNumber, bank, count)
                val ids2 = attempt2.map { it.id }.toSet()
                assertEquals("No duplicates within attempt 2 (Ch $chapterNumber)", 12, ids2.size)
                assertTrue(
                    "Attempt 2 in Ch $chapterNumber must include all 4 remaining unused questions",
                    ids2.containsAll(remainingUnusedAfter1)
                )

                // Attempt 3 must include the 4 questions skipped in Attempt 2 (no starvation)
                val skippedInAttempt2 = bank.map { it.id }.toSet() - ids2
                assertEquals(4, skippedInAttempt2.size)
                val attempt3 = repo.selectPracticalQuestionsForQuiz(chapterNumber, bank, count)
                val ids3 = attempt3.map { it.id }.toSet()
                assertEquals(12, ids3.size)
                assertTrue(
                    "Attempt 3 in Ch $chapterNumber must include all 4 questions not shown in Attempt 2",
                    ids3.containsAll(skippedInAttempt2)
                )
            }
        } finally {
            db.close()
        }
    }

    @Test
    fun `practical chapters with 12 questions return all 12 shuffled without duplicates across attempts`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val (db, repo) = createInMemoryRepo(context)
        try {
            val chaptersWith12 = listOf(3, 4, 5, 6, 10)
            for (chapterNumber in chaptersWith12) {
                val bank = PracticalQuizRegistry.getQuestionBank(chapterNumber)
                val count = PracticalQuizRegistry.getQuizQuestionCount(chapterNumber)
                assertEquals("Practical Ch $chapterNumber bank currently has exact minimum 12 questions", 12, bank.size)
                assertEquals(12, count)

                val bankIds = bank.map { it.id }.toSet()
                val orders = mutableSetOf<List<Int>>()
                repeat(4) { attemptIdx ->
                    val attempt = repo.selectPracticalQuestionsForQuiz(chapterNumber, bank, count)
                    assertEquals(12, attempt.size)
                    assertEquals(
                        "No duplicates in attempt ${attemptIdx + 1} (Ch $chapterNumber)",
                        12,
                        attempt.map { it.id }.toSet().size
                    )
                    assertEquals(
                        "Ch $chapterNumber questions must come strictly from Ch $chapterNumber bank",
                        bankIds,
                        attempt.map { it.id }.toSet()
                    )
                    orders.add(attempt.map { it.id })
                }
                assertTrue("Question order should be randomized across multiple attempts (Ch $chapterNumber)", orders.size > 1)
            }
        } finally {
            db.close()
        }
    }

    @Test
    fun `all 11 practical chapters remain strictly isolated from each other and from lesson quizzes`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val (db, repo) = createInMemoryRepo(context)
        try {
            // Take Lesson Ch 1 Attempt 1 first
            val lessonAttempt1 = repo.selectQuestionsForQuiz(1, Chapter1Questions.allQuestions, 15)
            val lessonUsedBeforePractical = db.lessonDao().getSettingDirect("used_questions_cycle_1")

            // Run quizzes across all 11 Practical chapters
            for (chapterNumber in 1..11) {
                val bank = PracticalQuizRegistry.getQuestionBank(chapterNumber)
                val count = PracticalQuizRegistry.getQuizQuestionCount(chapterNumber)
                val bankTexts = bank.map { it.question.en }.toSet()
                val lessonTexts = Chapter1Questions.allQuestions.map { it.questionText.en }.toSet()

                val selected = repo.selectPracticalQuestionsForQuiz(chapterNumber, bank, count)
                assertEquals(count, selected.size)

                selected.forEach { q ->
                    assertTrue(
                        "Ch $chapterNumber question must belong strictly to Ch $chapterNumber bank",
                        q.question.en in bankTexts
                    )
                    assertTrue(
                        "Ch $chapterNumber must never contain Lesson questions",
                        q.question.en !in lessonTexts
                    )
                }
            }

            // Verify Lesson Ch 1 cycle setting remained completely untouched
            val lessonUsedAfterPractical = db.lessonDao().getSettingDirect("used_questions_cycle_1")
            assertEquals(lessonUsedBeforePractical, lessonUsedAfterPractical)

            // Lesson Ch 1 Attempt 2 still has zero overlap with Lesson Ch 1 Attempt 1
            val lessonAttempt2 = repo.selectQuestionsForQuiz(1, Chapter1Questions.allQuestions, 15)
            assertEquals(
                emptySet<String>(),
                lessonAttempt1.map { it.id }.toSet().intersect(lessonAttempt2.map { it.id }.toSet())
            )
        } finally {
            db.close()
        }
    }

    @Test
    fun `practical quiz cycle history persists across database close and reopen`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val dbFile = File(context.cacheDir, "test_practical_restart_${System.nanoTime()}.db")
        dbFile.delete()

        try {
            val bank = PracticalChapter1Quiz.questionBank
            val prefs = LanguagePreferences.getInstance(context)

            // Session 1 (before app close)
            val db1 = Room.databaseBuilder(context, LessonDatabase::class.java, dbFile.absolutePath)
                .allowMainThreadQueries()
                .build()
            val repo1 = LessonProgressRepository(db1.lessonDao(), prefs)
            val attempt1 = repo1.selectPracticalQuestionsForQuiz(1, bank, 12)
            assertEquals(12, attempt1.size)
            db1.close()

            // Session 2 (after app restart / DB reopen)
            val db2 = Room.databaseBuilder(context, LessonDatabase::class.java, dbFile.absolutePath)
                .allowMainThreadQueries()
                .build()
            val repo2 = LessonProgressRepository(db2.lessonDao(), prefs)
            val attempt2 = repo2.selectPracticalQuestionsForQuiz(1, bank, 12)
            assertEquals(12, attempt2.size)
            assertEquals(
                "Attempt 2 after DB reopen must avoid all Attempt 1 questions",
                emptySet<Int>(),
                attempt1.map { it.id }.toSet().intersect(attempt2.map { it.id }.toSet())
            )
            db2.close()
        } finally {
            dbFile.delete()
        }
    }

    @Test
    fun `option shuffling preserves correct answer mapping and distributes positions across ABCD`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val (db, repo) = createInMemoryRepo(context)
        try {
            for (chapterNumber in 1..11) {
                val bank = PracticalQuizRegistry.getQuestionBank(chapterNumber)
                val bankById = bank.associateBy { it.id }

                val shuffledSession = repo.selectPracticalQuestionsForQuiz(chapterNumber, bank, 12)
                assertEquals(12, shuffledSession.size)

                // Balanced distribution: for 12 questions, indices 0..3 appear 3 times each
                val indexCounts = shuffledSession.groupingBy { it.correctAnswerIndex }.eachCount()
                for (optIdx in 0..3) {
                    assertEquals(
                        "Ch $chapterNumber option index $optIdx should be balanced (3 of 12)",
                        3,
                        indexCounts[optIdx]
                    )
                }

                // Every shuffled question's correct option text must match its original correct option text
                shuffledSession.forEach { shuffledQ ->
                    val originalQ = bankById[shuffledQ.id]!!
                    assertEquals(4, shuffledQ.options.size)
                    assertEquals(
                        originalQ.options[originalQ.correctAnswerIndex],
                        shuffledQ.options[shuffledQ.correctAnswerIndex]
                    )
                    assertEquals(
                        originalQ.options.toSet(),
                        shuffledQ.options.toSet()
                    )
                }
            }
        } finally {
            db.close()
        }
    }

    @Test
    fun `practical quiz history saves with chapterId 100 plus chapterNumber and matches lesson flow`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val (db, repo) = createInMemoryRepo(context)
        try {
            val bank = PracticalChapter1Quiz.questionBank
            val selected = repo.selectPracticalQuestionsForQuiz(1, bank, 12)

            // Simulate user answering 10 correctly, 2 wrongly
            val userAnswers = mutableMapOf<Int, Int>()
            selected.forEachIndexed { idx, q ->
                userAnswers[idx] = if (idx < 10) q.correctAnswerIndex else (q.correctAnswerIndex + 1) % 4
            }

            var score = 0
            selected.forEachIndexed { idx, q ->
                if (userAnswers[idx] == q.correctAnswerIndex) score++
            }
            assertEquals(10, score)
            val passed = score >= PracticalChapter1Quiz.PASSING_SCORE
            assertTrue(passed)

            repo.saveTestAttempt(
                chapterId = 101,
                score = score,
                totalQuestions = selected.size,
                percentage = (score * 100f) / selected.size,
                passed = passed
            )

            val savedAttempts = db.lessonDao().getTestAttemptsForChapter(101).first()
            assertEquals(1, savedAttempts.size)
            assertEquals(10, savedAttempts[0].score)
            assertEquals(12, savedAttempts[0].totalQuestions)
            assertTrue(savedAttempts[0].passed)
        } finally {
            db.close()
        }
    }

    @Test
    fun `ui flow in PracticalUnifiedChapterScreen starts quiz submits evaluates and retakes with non-repeating questions`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        // Clear any pre-existing Practical Ch 1 cycle in singleton DB so test runs from clean state
        runBlocking {
            val db = LessonDatabase.getInstance(context)
            db.lessonDao().saveSetting(com.example.lesson.db.AppSettingEntity("used_practical_questions_cycle_1", ""))
        }

        composeTestRule.setContent {
            PracticalUnifiedChapterScreen(
                chapterNumber = 1,
                chapterTitle = LocalizedText("Safe Working Practices", "Safe Working Practices", "Safe Working Practices"),
                chapterSubtitle = LocalizedText("4 Practical Topics", "4 Practical Topics", "4 Practical Topics"),
                topics = PracticalChapter1Data.getTopics(),
                initialTopicId = 1,
                currentLanguage = AppLanguage.ENGLISH,
                onBackClick = {},
                quizQuestionsProvider = { PracticalChapter1Quiz.getRandomQuiz() },
                passingScore = PracticalChapter1Quiz.PASSING_SCORE,
                questionBank = PracticalChapter1Quiz.questionBank,
                quizQuestionCount = PracticalChapter1Quiz.QUIZ_QUESTION_COUNT
            )
        }

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("practical_start_quiz_bottom_button").assertIsDisplayed().performClick()

        // Wait for async Room selection to launch the quiz runner
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("practical_option_0_q_1").fetchSemanticsNodes().isNotEmpty()
        }

        // Answer all 12 questions in Attempt 1
        for (qNum in 1..12) {
            composeTestRule.onNodeWithTag("practical_option_0_q_$qNum").performClick()
            composeTestRule.waitForIdle()
            if (qNum < 12) {
                composeTestRule.onNodeWithText("Next").performClick()
                composeTestRule.waitForIdle()
            }
        }

        // Verify Attempt 1 recorded 12 used Practical Ch 1 question IDs in Room
        val usedAfterAttempt1 = runBlocking {
            LessonDatabase.getInstance(context).lessonDao()
                .getSettingDirect("used_practical_questions_cycle_1") ?: ""
        }
        val idsAfter1 = usedAfterAttempt1.split(",").filter { it.isNotBlank() }.toSet()
        assertEquals("Attempt 1 should record 12 used Practical Ch 1 question IDs", 12, idsAfter1.size)

        // Submit Test and verify UnifiedModernResultScreen appears
        composeTestRule.onNodeWithTag("submit_practical_quiz_button").assertIsDisplayed().performClick()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("unified_test_result_screen").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithTag("unified_test_result_screen").assertIsDisplayed()

        // Click Retake Quiz -> launches Attempt 2 asynchronously from LessonProgressRepository
        composeTestRule.onNodeWithTag("result_retake_button").performClick()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("practical_option_0_q_1").fetchSemanticsNodes().isNotEmpty()
        }

        // Wait for cycle key update in Room and verify all 24 questions were now allocated across Attempt 1 + Attempt 2
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            val usedAfter2 = runBlocking {
                LessonDatabase.getInstance(context).lessonDao()
                    .getSettingDirect("used_practical_questions_cycle_1") ?: ""
            }
            usedAfter2.split(",").filter { it.isNotBlank() }.toSet().size == 24
        }
        val usedAfterAttempt2 = runBlocking {
            LessonDatabase.getInstance(context).lessonDao()
                .getSettingDirect("used_practical_questions_cycle_1") ?: ""
        }
        val idsAfter2 = usedAfterAttempt2.split(",").filter { it.isNotBlank() }.toSet()
        assertEquals("All 24 distinct questions in Ch 1 should now be used across UI Attempts 1 & 2", 24, idsAfter2.size)
        assertNotEquals(idsAfter1, idsAfter2)
    }
}
