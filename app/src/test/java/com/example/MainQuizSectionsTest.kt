package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.LanguagePreferences
import com.example.lesson.data.Chapter1Questions
import com.example.lesson.db.AppSettingEntity
import com.example.lesson.db.LessonDatabase
import com.example.lesson.db.LessonProgressRepository
import com.example.lesson.model.AppLanguage
import com.example.practical.data.PracticalChapter1Quiz
import com.example.quiz.data.MainQuizRepository
import com.example.quiz.model.MainQuizSelectionResult
import com.example.quiz.model.MainQuizSource
import com.example.quiz.model.MainQuizType
import com.example.quiz.model.computeMainQuizLiveScore
import com.example.quiz.ui.MainQuizResultScreen
import com.example.quiz.ui.MainQuizRunnerScreen
import com.example.ui.screens.QuizScreen
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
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
class MainQuizSectionsTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private fun createInMemoryDb(context: Context): LessonDatabase {
        return Room.inMemoryDatabaseBuilder(context, LessonDatabase::class.java)
            .allowMainThreadQueries()
            .build()
    }

    @Test
    fun `lesson quiz selects exactly 50 unique lesson questions distributed across all 16 chapters`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = createInMemoryDb(context)
        try {
            val repo = MainQuizRepository(db.lessonDao())
            val allLesson = repo.getAllLessonQuestions()
            assertTrue("Lesson bank should have >= 200 questions", allLesson.size >= 200)

            val res1 = repo.selectQuestionsForMainQuiz(MainQuizType.LESSON_QUIZ, random = Random(101))
            assertTrue(res1 is MainQuizSelectionResult.Success)
            val attempt1 = (res1 as MainQuizSelectionResult.Success).questions

            assertEquals(50, attempt1.size)
            assertEquals("No duplicate questions in Lesson Quiz", 50, attempt1.map { it.uniqueId }.toSet().size)
            assertTrue("All questions must be LESSON source", attempt1.all { it.source == MainQuizSource.LESSON })

            // Fair distribution across all 16 Lesson chapters on Attempt 1
            val representedChapters = attempt1.map { it.chapterNumber }.toSet()
            assertEquals("All 16 Lesson chapters should be fairly represented", (1..16).toSet(), representedChapters)

            // Attempts 2, 3, 4 should have ZERO overlap with earlier attempts (200 of 247 used)
            val seenIds = attempt1.map { it.uniqueId }.toMutableSet()
            repeat(3) { idx ->
                val res = repo.selectQuestionsForMainQuiz(MainQuizType.LESSON_QUIZ, random = Random(200 + idx))
                val qs = (res as MainQuizSelectionResult.Success).questions
                assertEquals(50, qs.size)
                assertEquals(50, qs.map { it.uniqueId }.toSet().size)
                val overlap = seenIds.intersect(qs.map { it.uniqueId }.toSet())
                assertEquals("Attempt ${idx + 2} should have 0 overlap with prior attempts", emptySet<String>(), overlap)
                seenIds.addAll(qs.map { it.uniqueId })
            }
            assertEquals(200, seenIds.size)

            // Attempt 5 exhausts the remaining unused questions (47) + 3 from used pool with 0 duplicates
            val remainingUnused = allLesson.map { it.uniqueId }.toSet() - seenIds
            val res5 = repo.selectQuestionsForMainQuiz(MainQuizType.LESSON_QUIZ, random = Random(305))
            val attempt5 = (res5 as MainQuizSelectionResult.Success).questions
            assertEquals(50, attempt5.size)
            assertEquals(50, attempt5.map { it.uniqueId }.toSet().size)
            assertTrue(
                "Attempt 5 must include all remaining unused Lesson questions",
                attempt5.map { it.uniqueId }.toSet().containsAll(remainingUnused)
            )
        } finally {
            db.close()
        }
    }

    @Test
    fun `practical quiz selects exactly 50 unique practical questions distributed across all 11 chapters`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = createInMemoryDb(context)
        try {
            val repo = MainQuizRepository(db.lessonDao())
            val allPractical = repo.getAllPracticalQuestions()
            assertEquals("All 11 Practical chapters combine to 188 questions", 188, allPractical.size)

            val res1 = repo.selectQuestionsForMainQuiz(MainQuizType.PRACTICAL_QUIZ, random = Random(11))
            val attempt1 = (res1 as MainQuizSelectionResult.Success).questions

            assertEquals(50, attempt1.size)
            assertEquals("No duplicate questions in Practical Quiz", 50, attempt1.map { it.uniqueId }.toSet().size)
            assertTrue("All questions must be PRACTICAL source", attempt1.all { it.source == MainQuizSource.PRACTICAL })

            // Fair distribution across all 11 Practical chapters (each gets 4 or 5 questions)
            val chapterCounts = attempt1.groupingBy { it.chapterNumber }.eachCount()
            assertEquals("All 11 Practical chapters must be represented", (1..11).toSet(), chapterCounts.keys)
            chapterCounts.values.forEach { count ->
                assertTrue("Each Practical chapter should have 4 or 5 questions (got $count)", count in 4..5)
            }

            // Attempts 1, 2, 3 (150 unique of 188) must have ZERO overlap
            val seenIds = attempt1.map { it.uniqueId }.toMutableSet()
            repeat(2) { idx ->
                val res = repo.selectQuestionsForMainQuiz(MainQuizType.PRACTICAL_QUIZ, random = Random(20 + idx))
                val qs = (res as MainQuizSelectionResult.Success).questions
                assertEquals(50, qs.size)
                assertEquals(50, qs.map { it.uniqueId }.toSet().size)
                assertEquals(emptySet<String>(), seenIds.intersect(qs.map { it.uniqueId }.toSet()))
                seenIds.addAll(qs.map { it.uniqueId })
            }
            assertEquals(150, seenIds.size)

            // Attempt 4 includes all 38 remaining unused questions + 12 reused with 0 in-attempt duplicates
            val remaining38 = allPractical.map { it.uniqueId }.toSet() - seenIds
            assertEquals(38, remaining38.size)
            val res4 = repo.selectQuestionsForMainQuiz(MainQuizType.PRACTICAL_QUIZ, random = Random(44))
            val attempt4 = (res4 as MainQuizSelectionResult.Success).questions
            assertEquals(50, attempt4.size)
            assertEquals(50, attempt4.map { it.uniqueId }.toSet().size)
            assertTrue(attempt4.map { it.uniqueId }.toSet().containsAll(remaining38))
        } finally {
            db.close()
        }
    }

    @Test
    fun `full copa mock test contains 50 lesson and 50 practical mixed together with no duplicates`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = createInMemoryDb(context)
        try {
            val repo = MainQuizRepository(db.lessonDao())

            val res1 = repo.selectQuestionsForMainQuiz(MainQuizType.FULL_MOCK_TEST, random = Random(77))
            val mock1 = (res1 as MainQuizSelectionResult.Success).questions

            assertEquals(100, mock1.size)
            assertEquals("Zero duplicates in 100-question Mock Test", 100, mock1.map { it.uniqueId }.toSet().size)
            assertEquals(50, mock1.count { it.source == MainQuizSource.LESSON })
            assertEquals(50, mock1.count { it.source == MainQuizSource.PRACTICAL })

            // Verify Lesson and Practical questions are MIXED, not separated into 50+50 blocks
            val firstHalfSources = mock1.take(50).map { it.source }.toSet()
            val secondHalfSources = mock1.drop(50).map { it.source }.toSet()
            assertEquals(
                "First 50 questions must mix Lesson and Practical",
                setOf(MainQuizSource.LESSON, MainQuizSource.PRACTICAL),
                firstHalfSources
            )
            assertEquals(
                "Second 50 questions must mix Lesson and Practical",
                setOf(MainQuizSource.LESSON, MainQuizSource.PRACTICAL),
                secondHalfSources
            )

            // Verify Attempt 2 has 0 overlap with Attempt 1 across all 100 questions
            val res2 = repo.selectQuestionsForMainQuiz(MainQuizType.FULL_MOCK_TEST, random = Random(88))
            val mock2 = (res2 as MainQuizSelectionResult.Success).questions
            assertEquals(100, mock2.size)
            assertEquals(
                "Mock Test Attempt 2 must avoid all 100 questions from Attempt 1",
                emptySet<String>(),
                mock1.map { it.uniqueId }.toSet().intersect(mock2.map { it.uniqueId }.toSet())
            )
        } finally {
            db.close()
        }
    }

    @Test
    fun `option shuffling preserves exact correct answer mapping and balances A B C D across all 3 quizzes`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = createInMemoryDb(context)
        try {
            val repo = MainQuizRepository(db.lessonDao())
            val origById = (repo.getAllLessonQuestions() + repo.getAllPracticalQuestions()).associateBy { it.uniqueId }

            for (quizType in MainQuizType.entries) {
                val res = repo.selectQuestionsForMainQuiz(quizType, random = Random(500 + quizType.ordinal))
                val qs = (res as MainQuizSelectionResult.Success).questions
                assertEquals(quizType.requiredQuestions, qs.size)

                // Check balanced A/B/C/D frequency (50 -> 12 or 13 each; 100 -> 25 each)
                val counts = qs.groupingBy { it.correctOptionIndex }.eachCount()
                assertEquals(setOf(0, 1, 2, 3), counts.keys)
                val minExpected = quizType.requiredQuestions / 4
                val maxExpected = (quizType.requiredQuestions + 3) / 4
                counts.values.forEach { freq ->
                    assertTrue("Balanced option count expected in $minExpected..$maxExpected, got $freq", freq in minExpected..maxExpected)
                }

                // Verify correct option text matches original question's correct option text
                qs.forEach { shuffled ->
                    val orig = origById[shuffled.uniqueId]!!
                    assertEquals(4, shuffled.options.size)
                    assertEquals(
                        orig.options[orig.correctOptionIndex],
                        shuffled.options[shuffled.correctOptionIndex]
                    )
                    assertEquals(orig.options.toSet(), shuffled.options.toSet())
                }
            }
        } finally {
            db.close()
        }
    }

    @Test
    fun `insufficient question bank never invents or duplicates questions and reports exact counts`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = createInMemoryDb(context)
        try {
            val repo = MainQuizRepository(db.lessonDao())
            val smallLessonPool = repo.getAllLessonQuestions().take(30)
            val smallPracticalPool = repo.getAllPracticalQuestions().take(25)

            val lessonRes = repo.selectQuestionsForMainQuiz(
                quizType = MainQuizType.LESSON_QUIZ,
                lessonPool = smallLessonPool
            )
            assertTrue(lessonRes is MainQuizSelectionResult.InsufficientQuestions)
            val lessonErr = lessonRes as MainQuizSelectionResult.InsufficientQuestions
            assertEquals(50, lessonErr.requiredCount)
            assertEquals(30, lessonErr.availableCount)
            assertTrue(lessonErr.detailMessage.en.contains("30"))
            assertTrue(lessonErr.detailMessage.en.contains("50"))

            val practicalRes = repo.selectQuestionsForMainQuiz(
                quizType = MainQuizType.PRACTICAL_QUIZ,
                practicalPool = smallPracticalPool
            )
            assertTrue(practicalRes is MainQuizSelectionResult.InsufficientQuestions)
            assertEquals(25, (practicalRes as MainQuizSelectionResult.InsufficientQuestions).availableCount)

            val mockRes = repo.selectQuestionsForMainQuiz(
                quizType = MainQuizType.FULL_MOCK_TEST,
                lessonPool = smallLessonPool,
                practicalPool = repo.getAllPracticalQuestions()
            )
            assertTrue(mockRes is MainQuizSelectionResult.InsufficientQuestions)
            assertEquals(100, (mockRes as MainQuizSelectionResult.InsufficientQuestions).requiredCount)
        } finally {
            db.close()
        }
    }

    @Test
    fun `evaluation metrics and independent history persist across database close and reopen`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val dbFile = File(context.cacheDir, "test_main_quiz_restart_${System.nanoTime()}.db")
        dbFile.delete()

        try {
            // Session 1: Run Lesson Quiz, Practical Quiz, and Mock Test + save attempts
            val db1 = Room.databaseBuilder(context, LessonDatabase::class.java, dbFile.absolutePath)
                .allowMainThreadQueries()
                .build()
            val repo1 = MainQuizRepository(db1.lessonDao())
            val chapterRepo1 = LessonProgressRepository(db1.lessonDao(), LanguagePreferences.getInstance(context))

            // Seed existing chapter quiz progress to verify it is NEVER disturbed
            chapterRepo1.saveTestAttempt(chapterId = 1, score = 14, totalQuestions = 15, percentage = 93.3f, passed = true)
            val chapterLessonQ1 = chapterRepo1.selectQuestionsForQuiz(1, Chapter1Questions.allQuestions, 15)
            val chapterPracticalQ1 = chapterRepo1.selectPracticalQuestionsForQuiz(1, PracticalChapter1Quiz.questionBank, 12)

            // Main Quiz Attempt 1 for all 3 sections
            val mainLesson1 = (repo1.selectQuestionsForMainQuiz(MainQuizType.LESSON_QUIZ) as MainQuizSelectionResult.Success).questions
            val mainPractical1 = (repo1.selectQuestionsForMainQuiz(MainQuizType.PRACTICAL_QUIZ) as MainQuizSelectionResult.Success).questions
            val mainMock1 = (repo1.selectQuestionsForMainQuiz(MainQuizType.FULL_MOCK_TEST) as MainQuizSelectionResult.Success).questions

            // Simulate Mock Test answers: 70 correct, 15 wrong, 15 unattempted, time = 325s
            val mockAnswers = mutableMapOf<Int, Int>()
            mainMock1.forEachIndexed { idx, q ->
                when {
                    idx < 70 -> mockAnswers[idx] = q.correctOptionIndex
                    idx < 85 -> mockAnswers[idx] = (q.correctOptionIndex + 1) % 4
                }
            }
            val mockEval = repo1.evaluateSubmission(
                quizType = MainQuizType.FULL_MOCK_TEST,
                questions = mainMock1,
                selectedAnswers = mockAnswers,
                timeTakenSeconds = 325L
            )
            assertEquals(100, mockEval.attemptRecord.totalQuestions)
            assertEquals(85, mockEval.attemptRecord.attemptedQuestions)
            assertEquals(15, mockEval.attemptRecord.unattemptedQuestions)
            assertEquals(70, mockEval.attemptRecord.correctAnswers)
            assertEquals(15, mockEval.attemptRecord.wrongAnswers)
            assertEquals(70.0f, mockEval.attemptRecord.percentage, 0.01f)
            assertTrue("70/100 meets the 60/100 (60%) passing requirement", mockEval.attemptRecord.passed)
            assertEquals(60, mockEval.attemptRecord.passingMarks)
            assertEquals(0, mockEval.attemptRecord.moreCorrectNeededToPass)
            assertEquals(325L, mockEval.attemptRecord.timeTakenSeconds)
            assertEquals(50, mockEval.lessonTotalCount)
            assertEquals(50, mockEval.practicalTotalCount)

            repo1.saveAttemptRecord(mockEval.attemptRecord)
            db1.close()

            // Session 2: Simulate App Restart by reopening DB
            val db2 = Room.databaseBuilder(context, LessonDatabase::class.java, dbFile.absolutePath)
                .allowMainThreadQueries()
                .build()
            val repo2 = MainQuizRepository(db2.lessonDao())
            val chapterRepo2 = LessonProgressRepository(db2.lessonDao(), LanguagePreferences.getInstance(context))

            // 1. Saved Mock Test history survived restart (including passed status and passingMarks)
            val savedMockHistory = repo2.getAttemptHistoryDirect(MainQuizType.FULL_MOCK_TEST)
            assertEquals(1, savedMockHistory.size)
            assertEquals(70, savedMockHistory[0].correctAnswers)
            assertEquals(15, savedMockHistory[0].wrongAnswers)
            assertEquals(15, savedMockHistory[0].unattemptedQuestions)
            assertTrue(savedMockHistory[0].passed)
            assertEquals(60, savedMockHistory[0].passingMarks)
            assertEquals(325L, savedMockHistory[0].timeTakenSeconds)

            // 2. Main Quiz randomization cycles survived restart (0 overlap with pre-restart attempts)
            val mainLesson2 = (repo2.selectQuestionsForMainQuiz(MainQuizType.LESSON_QUIZ) as MainQuizSelectionResult.Success).questions
            val mainPractical2 = (repo2.selectQuestionsForMainQuiz(MainQuizType.PRACTICAL_QUIZ) as MainQuizSelectionResult.Success).questions
            val mainMock2 = (repo2.selectQuestionsForMainQuiz(MainQuizType.FULL_MOCK_TEST) as MainQuizSelectionResult.Success).questions

            assertEquals(emptySet<String>(), mainLesson1.map { it.uniqueId }.toSet().intersect(mainLesson2.map { it.uniqueId }.toSet()))
            assertEquals(emptySet<String>(), mainPractical1.map { it.uniqueId }.toSet().intersect(mainPractical2.map { it.uniqueId }.toSet()))
            assertEquals(emptySet<String>(), mainMock1.map { it.uniqueId }.toSet().intersect(mainMock2.map { it.uniqueId }.toSet()))

            // 3. Existing Lesson & Practical chapter quiz history and cycles remained 100% untouched!
            val chapterAttempts = db2.lessonDao().getAllTestAttempts().first()
            assertEquals("Only the original chapter attempt should exist in test_attempts", 1, chapterAttempts.size)
            assertEquals(1, chapterAttempts[0].chapterId)
            assertEquals(14, chapterAttempts[0].score)

            val chapterLessonQ2 = chapterRepo2.selectQuestionsForQuiz(1, Chapter1Questions.allQuestions, 15)
            assertEquals(emptySet<String>(), chapterLessonQ1.map { it.id }.toSet().intersect(chapterLessonQ2.map { it.id }.toSet()))

            val chapterPracticalQ2 = chapterRepo2.selectPracticalQuestionsForQuiz(1, PracticalChapter1Quiz.questionBank, 12)
            assertEquals(emptySet<Int>(), chapterPracticalQ1.map { it.id }.toSet().intersect(chapterPracticalQ2.map { it.id }.toSet()))

            db2.close()
        } finally {
            dbFile.delete()
        }
    }

    @Test
    fun `trilingual labels exist for English Hindi and Gujarati across all 3 quiz sections`() {
        for (type in MainQuizType.entries) {
            for (lang in AppLanguage.entries) {
                assertTrue(type.displayTitle(lang).isNotBlank())
                assertTrue(type.shortTitle(lang).isNotBlank())
                assertTrue(type.subtitle(lang).isNotBlank())
            }
            assertNotEquals(type.shortTitle(AppLanguage.ENGLISH), type.shortTitle(AppLanguage.HINDI))
            assertNotEquals(type.shortTitle(AppLanguage.ENGLISH), type.shortTitle(AppLanguage.GUJARATI))
        }
    }

    @Test
    fun `ui renders all 3 main quiz cards and completes quiz submit review retake and return flow`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        runBlocking {
            val dao = LessonDatabase.getInstance(context).lessonDao()
            dao.saveSetting(AppSettingEntity(MainQuizRepository.KEY_CYCLE_LESSON, ""))
            dao.saveSetting(AppSettingEntity(MainQuizRepository.KEY_ATTEMPTS_LESSON, ""))
        }

        composeTestRule.setContent {
            QuizScreen(
                currentLanguage = AppLanguage.ENGLISH,
                onBackClick = {},
                onNavigateSection = {},
                onStartQuiz = {}
            )
        }

        composeTestRule.waitForIdle()

        // Verify all 3 Main Quiz cards exist on the Main QUIZ screen
        composeTestRule.onNodeWithTag("main_quiz_sections_list")
            .performScrollToNode(hasTestTag("main_quiz_card_lesson"))
        composeTestRule.onNodeWithTag("main_quiz_card_lesson").assertIsDisplayed()

        composeTestRule.onNodeWithTag("main_quiz_sections_list")
            .performScrollToNode(hasTestTag("main_quiz_card_practical"))
        composeTestRule.onNodeWithTag("main_quiz_card_practical").assertIsDisplayed()

        composeTestRule.onNodeWithTag("main_quiz_sections_list")
            .performScrollToNode(hasTestTag("main_quiz_card_mock"))
        composeTestRule.onNodeWithTag("main_quiz_card_mock").assertIsDisplayed()

        // Start LESSON QUIZ (50 questions)
        composeTestRule.onNodeWithTag("main_quiz_sections_list")
            .performScrollToNode(hasTestTag("main_quiz_card_lesson"))
        composeTestRule.onNodeWithTag("start_main_quiz_lesson").performClick()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("main_quiz_runner_screen_lesson").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithText("Question 1 of 50").assertIsDisplayed()

        // Select option A on Q1, navigate Next -> Q2, select option B, navigate Previous -> Q1
        composeTestRule.onNodeWithTag("main_quiz_question_content_list")
            .performScrollToNode(hasTestTag("main_quiz_option_0_q_1"))
        composeTestRule.onNodeWithTag("main_quiz_option_0_q_1").performClick()
        composeTestRule.onNodeWithTag("main_quiz_next_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Question 2 of 50").assertIsDisplayed()
        composeTestRule.onNodeWithTag("main_quiz_question_content_list")
            .performScrollToNode(hasTestTag("main_quiz_option_1_q_2"))
        composeTestRule.onNodeWithTag("main_quiz_option_1_q_2").performClick()
        composeTestRule.onNodeWithTag("main_quiz_prev_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Question 1 of 50").assertIsDisplayed()

        // Click Submit Test -> confirm dialog -> verify Result screen displays
        composeTestRule.onNodeWithTag("main_quiz_submit_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("main_quiz_confirm_submit_button").assertIsDisplayed().performClick()

        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("main_quiz_result_screen_lesson").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithTag("main_quiz_review_answers_button").assertIsDisplayed()
        composeTestRule.onNodeWithTag("main_quiz_retake_button").assertIsDisplayed()
        composeTestRule.onNodeWithTag("main_quiz_return_home_button").assertIsDisplayed()

        // Click Retake Quiz -> launches fresh Attempt 2 (total 100 unique IDs recorded in cycle)
        composeTestRule.onNodeWithTag("main_quiz_retake_button").performClick()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("main_quiz_runner_screen_lesson").fetchSemanticsNodes().isNotEmpty()
        }
        val usedAfterRetake = runBlocking {
            LessonDatabase.getInstance(context).lessonDao()
                .getSettingDirect(MainQuizRepository.KEY_CYCLE_LESSON) ?: ""
        }
        assertEquals(100, usedAfterRetake.split(",").filter { it.isNotBlank() }.toSet().size)

        // Exit back to Main QUIZ home screen
        composeTestRule.onNodeWithTag("main_quiz_exit_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("main_quiz_confirm_exit_button").performClick()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("main_quiz_sections_list").fetchSemanticsNodes().isNotEmpty()
        }

        // Start PRACTICAL QUIZ (50 questions) and exit back
        composeTestRule.onNodeWithTag("main_quiz_sections_list")
            .performScrollToNode(hasTestTag("main_quiz_card_practical"))
        composeTestRule.onNodeWithTag("start_main_quiz_practical").performClick()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("main_quiz_runner_screen_practical").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithText("Question 1 of 50").assertIsDisplayed()

        composeTestRule.onNodeWithTag("main_quiz_exit_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("main_quiz_confirm_exit_button").performClick()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("main_quiz_sections_list").fetchSemanticsNodes().isNotEmpty()
        }

        // Start FULL COPA MOCK TEST (100 questions)
        composeTestRule.onNodeWithTag("main_quiz_sections_list")
            .performScrollToNode(hasTestTag("main_quiz_card_mock"))
        composeTestRule.onNodeWithTag("start_main_quiz_mock").performClick()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithTag("main_quiz_runner_screen_mock").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithText("Question 1 of 100").assertIsDisplayed()
    }

    @Test
    fun `instant live feedback locking live score and final match work for LESSON QUIZ 50Q`() {
        verifyInstantLiveResultFlowForSection(MainQuizType.LESSON_QUIZ, expectedTotal = 50)
    }

    @Test
    fun `instant live feedback locking live score and final match work for PRACTICAL QUIZ 50Q`() {
        verifyInstantLiveResultFlowForSection(MainQuizType.PRACTICAL_QUIZ, expectedTotal = 50)
    }

    @Test
    fun `instant live feedback locking live score and final match work for FULL COPA MOCK TEST 100Q`() {
        verifyInstantLiveResultFlowForSection(MainQuizType.FULL_MOCK_TEST, expectedTotal = 100)
    }

    private fun verifyInstantLiveResultFlowForSection(
        quizType: MainQuizType,
        expectedTotal: Int
    ) {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = createInMemoryDb(context)
        try {
            val repo = MainQuizRepository(db.lessonDao())
            val questions = runBlocking {
                (repo.selectQuestionsForMainQuiz(quizType, random = Random(900 + quizType.ordinal))
                    as MainQuizSelectionResult.Success).questions
            }
            assertEquals(expectedTotal, questions.size)

            var submittedMap: Map<Int, Int>? = null
            var submittedSeconds: Long = -1L

            composeTestRule.setContent {
                MainQuizRunnerScreen(
                    quizType = quizType,
                    questions = questions,
                    currentLanguage = AppLanguage.ENGLISH,
                    onLanguageChange = {},
                    onSubmitQuiz = { answers, seconds ->
                        submittedMap = answers
                        submittedSeconds = seconds
                    },
                    onExitQuiz = {}
                )
            }

            composeTestRule.waitForIdle()

            // Initial live score: Total = expectedTotal, Attempted = 0, Remaining = expectedTotal,
            // Correct = 0, Wrong = 0, Live Score = 0/expectedTotal, Passing Marks = 30/50 or 60/100.
            // Final PASS/FAIL badge MUST NOT appear during the quiz before submission.
            val expectedPassingMarks = quizType.passingMarksFor(expectedTotal)
            val expectedPassingText = "Passing Marks: $expectedPassingMarks/$expectedTotal"

            composeTestRule.onNodeWithText("Total: $expectedTotal").assertIsDisplayed()
            composeTestRule.onNodeWithText("Attempted: 0").assertIsDisplayed()
            composeTestRule.onNodeWithText("Remaining: $expectedTotal").assertIsDisplayed()
            composeTestRule.onNodeWithText("Correct: 0").assertIsDisplayed()
            composeTestRule.onNodeWithText("Wrong: 0").assertIsDisplayed()
            composeTestRule.onNodeWithText("Live Score: 0/$expectedTotal").assertIsDisplayed()
            composeTestRule.onNodeWithText(expectedPassingText).assertIsDisplayed()
            assertTrue(
                "Final PASS/FAIL badge must not be shown before submission",
                composeTestRule.onAllNodesWithTag("main_quiz_result_status_badge").fetchSemanticsNodes().isEmpty()
            )

            // --- Q1: Answer CORRECTLY ---
            val q1Correct = questions[0].correctOptionIndex
            val q1Wrong = (q1Correct + 1) % 4
            composeTestRule.onNodeWithTag("main_quiz_question_content_list")
                .performScrollToNode(hasTestTag("main_quiz_option_${q1Correct}_q_1"))
            composeTestRule.onNodeWithTag("main_quiz_option_${q1Correct}_q_1").performClick()
            composeTestRule.waitForIdle()

            // Immediate green feedback + Green Tick icon + updated live score (1/Total, NOT 1/1)
            composeTestRule.onNodeWithTag(
                "main_quiz_option_correct_icon_${q1Correct}_q_1",
                useUnmergedTree = true
            ).assertIsDisplayed()
            composeTestRule.onNodeWithTag("main_quiz_question_content_list")
                .performScrollToNode(hasTestTag("main_quiz_instant_feedback_card"))
            composeTestRule.onNodeWithText("Correct Answer!").assertIsDisplayed()
            if (questions[0].explanation.en.isNotBlank()) {
                composeTestRule.onNodeWithTag("main_quiz_explanation_card").assertIsDisplayed()
            }

            composeTestRule.onNodeWithText("Attempted: 1").assertIsDisplayed()
            composeTestRule.onNodeWithText("Remaining: ${expectedTotal - 1}").assertIsDisplayed()
            composeTestRule.onNodeWithText("Correct: 1").assertIsDisplayed()
            composeTestRule.onNodeWithText("Wrong: 0").assertIsDisplayed()
            composeTestRule.onNodeWithText("Live Score: 1/$expectedTotal").assertIsDisplayed()
            composeTestRule.onNodeWithText(expectedPassingText).assertIsDisplayed()

            // Lock check: clicking a wrong option on Q1 after answering must NOT change score or answer
            composeTestRule.onNodeWithTag("main_quiz_question_content_list")
                .performScrollToNode(hasTestTag("main_quiz_option_${q1Wrong}_q_1"))
            composeTestRule.onNodeWithTag("main_quiz_option_${q1Wrong}_q_1").performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithText("Attempted: 1").assertIsDisplayed()
            composeTestRule.onNodeWithText("Correct: 1").assertIsDisplayed()
            composeTestRule.onNodeWithText("Wrong: 0").assertIsDisplayed()
            composeTestRule.onNodeWithText("Live Score: 1/$expectedTotal").assertIsDisplayed()

            // --- Q2: Answer WRONGLY ---
            composeTestRule.onNodeWithTag("main_quiz_next_button").performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithText("Question 2 of $expectedTotal").assertIsDisplayed()

            val q2Correct = questions[1].correctOptionIndex
            val q2Wrong = (q2Correct + 1) % 4
            composeTestRule.onNodeWithTag("main_quiz_question_content_list")
                .performScrollToNode(hasTestTag("main_quiz_option_${q2Wrong}_q_2"))
            composeTestRule.onNodeWithTag("main_quiz_option_${q2Wrong}_q_2").performClick()
            composeTestRule.waitForIdle()

            // Immediate red feedback on wrong option AND green highlight on correct option
            composeTestRule.onNodeWithTag(
                "main_quiz_option_wrong_icon_${q2Wrong}_q_2",
                useUnmergedTree = true
            ).assertIsDisplayed()
            composeTestRule.onNodeWithTag("main_quiz_question_content_list")
                .performScrollToNode(hasTestTag("main_quiz_option_${q2Correct}_q_2"))
            composeTestRule.onNodeWithTag(
                "main_quiz_option_correct_icon_${q2Correct}_q_2",
                useUnmergedTree = true
            ).assertIsDisplayed()
            composeTestRule.onNodeWithTag("main_quiz_question_content_list")
                .performScrollToNode(hasTestTag("main_quiz_instant_feedback_card"))
            composeTestRule.onNodeWithText("Wrong Answer!").assertIsDisplayed()
            composeTestRule.onNodeWithTag("main_quiz_instant_correct_reveal").assertIsDisplayed()

            // Live score stays 1/Total (never 1/2), Passing Marks stays fixed
            composeTestRule.onNodeWithText("Attempted: 2").assertIsDisplayed()
            composeTestRule.onNodeWithText("Remaining: ${expectedTotal - 2}").assertIsDisplayed()
            composeTestRule.onNodeWithText("Correct: 1").assertIsDisplayed()
            composeTestRule.onNodeWithText("Wrong: 1").assertIsDisplayed()
            composeTestRule.onNodeWithText("Live Score: 1/$expectedTotal").assertIsDisplayed()
            composeTestRule.onNodeWithText(expectedPassingText).assertIsDisplayed()

            // --- Q3: Leave UNANSWERED, move to Q4, verify unanswered Q3 is NOT counted as wrong ---
            composeTestRule.onNodeWithTag("main_quiz_next_button").performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithText("Question 3 of $expectedTotal").assertIsDisplayed()
            composeTestRule.onNodeWithTag("main_quiz_next_button").performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithText("Question 4 of $expectedTotal").assertIsDisplayed()

            // Still Attempted: 2, Correct: 1, Wrong: 1 (Q3 was NOT marked wrong)
            composeTestRule.onNodeWithText("Attempted: 2").assertIsDisplayed()
            composeTestRule.onNodeWithText("Correct: 1").assertIsDisplayed()
            composeTestRule.onNodeWithText("Wrong: 1").assertIsDisplayed()
            composeTestRule.onNodeWithText("Remaining: ${expectedTotal - 2}").assertIsDisplayed()
            composeTestRule.onNodeWithText("Live Score: 1/$expectedTotal").assertIsDisplayed()
            composeTestRule.onNodeWithText(expectedPassingText).assertIsDisplayed()

            // --- Navigate back to Q1 via chip: previously selected answer & feedback persist, no double-count ---
            composeTestRule.onNodeWithTag("main_quiz_q_chip_1").performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithText("Question 1 of $expectedTotal").assertIsDisplayed()
            composeTestRule.onNodeWithTag("main_quiz_question_content_list")
                .performScrollToNode(hasTestTag("main_quiz_instant_feedback_card"))
            composeTestRule.onNodeWithText("Correct Answer!").assertIsDisplayed()
            composeTestRule.onNodeWithText("Attempted: 2").assertIsDisplayed()
            composeTestRule.onNodeWithText("Correct: 1").assertIsDisplayed()
            composeTestRule.onNodeWithText("Wrong: 1").assertIsDisplayed()
            composeTestRule.onNodeWithText("Live Score: 1/$expectedTotal").assertIsDisplayed()

            // --- Submit Test and verify Final Evaluated Result matches Live Score EXACTLY ---
            composeTestRule.onNodeWithTag("main_quiz_submit_button").performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("main_quiz_confirm_submit_button").performClick()
            composeTestRule.waitForIdle()

            val finalAnswers = requireNotNull(submittedMap)
            assertTrue("Elapsed seconds should be >= 0", submittedSeconds >= 0L)

            val liveFinal = computeMainQuizLiveScore(questions, finalAnswers)
            val evaluated = repo.evaluateSubmission(
                quizType = quizType,
                questions = questions,
                selectedAnswers = finalAnswers,
                timeTakenSeconds = submittedSeconds
            )

            assertEquals(expectedTotal, evaluated.attemptRecord.totalQuestions)
            assertEquals(2, evaluated.attemptRecord.attemptedQuestions)
            assertEquals(expectedTotal - 2, evaluated.attemptRecord.unattemptedQuestions)
            assertEquals(1, evaluated.attemptRecord.correctAnswers)
            assertEquals(1, evaluated.attemptRecord.wrongAnswers)
            assertEquals(expectedPassingMarks, evaluated.attemptRecord.passingMarks)
            assertFalse("1/$expectedTotal must FAIL", evaluated.attemptRecord.passed)

            // Exact equality between live score and final submission record
            assertEquals(liveFinal.totalQuestions, evaluated.attemptRecord.totalQuestions)
            assertEquals(liveFinal.attemptedQuestions, evaluated.attemptRecord.attemptedQuestions)
            assertEquals(liveFinal.remainingQuestions, evaluated.attemptRecord.unattemptedQuestions)
            assertEquals(liveFinal.correctAnswers, evaluated.attemptRecord.correctAnswers)
            assertEquals(liveFinal.wrongAnswers, evaluated.attemptRecord.wrongAnswers)
            assertEquals(liveFinal.percentage, evaluated.attemptRecord.percentage, 0.001f)
            assertEquals("1/$expectedTotal", liveFinal.liveScoreDisplay)
        } finally {
            db.close()
        }
    }

    @Test
    fun `passing marks 60 percent boundary checks pass and fail accurately for all 3 quizzes`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = createInMemoryDb(context)
        try {
            val repo = MainQuizRepository(db.lessonDao())

            // Helper to construct an answer map with exact correctCount and wrongCount
            fun buildAnswers(
                questions: List<com.example.quiz.model.MainQuizQuestion>,
                correctCount: Int,
                wrongCount: Int
            ): Map<Int, Int> {
                val map = mutableMapOf<Int, Int>()
                for (i in 0 until correctCount) {
                    map[i] = questions[i].correctOptionIndex
                }
                for (i in correctCount until (correctCount + wrongCount)) {
                    map[i] = (questions[i].correctOptionIndex + 1) % 4
                }
                return map
            }

            // 1. LESSON QUIZ (50Q, Passing Marks = 30/50)
            val lessonQs = (repo.selectQuestionsForMainQuiz(MainQuizType.LESSON_QUIZ, random = Random(1001))
                as MainQuizSelectionResult.Success).questions
            val lesson29 = repo.evaluateSubmission(MainQuizType.LESSON_QUIZ, lessonQs, buildAnswers(lessonQs, 29, 10), 120L)
            assertEquals(30, lesson29.attemptRecord.passingMarks)
            assertFalse("LESSON QUIZ 29/50 must FAIL", lesson29.attemptRecord.passed)
            assertEquals(1, lesson29.attemptRecord.moreCorrectNeededToPass)
            assertEquals(58.0f, lesson29.attemptRecord.percentage, 0.01f)

            val lesson30 = repo.evaluateSubmission(MainQuizType.LESSON_QUIZ, lessonQs, buildAnswers(lessonQs, 30, 10), 125L)
            assertEquals(30, lesson30.attemptRecord.passingMarks)
            assertTrue("LESSON QUIZ 30/50 must PASS", lesson30.attemptRecord.passed)
            assertEquals(0, lesson30.attemptRecord.moreCorrectNeededToPass)
            assertEquals(60.0f, lesson30.attemptRecord.percentage, 0.01f)

            // 2. PRACTICAL QUIZ (50Q, Passing Marks = 30/50)
            val practicalQs = (repo.selectQuestionsForMainQuiz(MainQuizType.PRACTICAL_QUIZ, random = Random(1002))
                as MainQuizSelectionResult.Success).questions
            val practical29 = repo.evaluateSubmission(MainQuizType.PRACTICAL_QUIZ, practicalQs, buildAnswers(practicalQs, 29, 5), 110L)
            assertEquals(30, practical29.attemptRecord.passingMarks)
            assertFalse("PRACTICAL QUIZ 29/50 must FAIL", practical29.attemptRecord.passed)
            assertEquals(1, practical29.attemptRecord.moreCorrectNeededToPass)
            assertEquals(58.0f, practical29.attemptRecord.percentage, 0.01f)

            val practical30 = repo.evaluateSubmission(MainQuizType.PRACTICAL_QUIZ, practicalQs, buildAnswers(practicalQs, 30, 5), 115L)
            assertEquals(30, practical30.attemptRecord.passingMarks)
            assertTrue("PRACTICAL QUIZ 30/50 must PASS", practical30.attemptRecord.passed)
            assertEquals(0, practical30.attemptRecord.moreCorrectNeededToPass)
            assertEquals(60.0f, practical30.attemptRecord.percentage, 0.01f)

            // 3. FULL COPA MOCK TEST (100Q, Passing Marks = 60/100)
            val mockQs = (repo.selectQuestionsForMainQuiz(MainQuizType.FULL_MOCK_TEST, random = Random(1003))
                as MainQuizSelectionResult.Success).questions
            val mock59 = repo.evaluateSubmission(MainQuizType.FULL_MOCK_TEST, mockQs, buildAnswers(mockQs, 59, 20), 600L)
            assertEquals(60, mock59.attemptRecord.passingMarks)
            assertFalse("FULL COPA MOCK TEST 59/100 must FAIL", mock59.attemptRecord.passed)
            assertEquals(1, mock59.attemptRecord.moreCorrectNeededToPass)
            assertEquals(59.0f, mock59.attemptRecord.percentage, 0.01f)

            val mock60 = repo.evaluateSubmission(MainQuizType.FULL_MOCK_TEST, mockQs, buildAnswers(mockQs, 60, 20), 610L)
            assertEquals(60, mock60.attemptRecord.passingMarks)
            assertTrue("FULL COPA MOCK TEST 60/100 must PASS", mock60.attemptRecord.passed)
            assertEquals(0, mock60.attemptRecord.moreCorrectNeededToPass)
            assertEquals(60.0f, mock60.attemptRecord.percentage, 0.01f)
        } finally {
            db.close()
        }
    }

    @Test
    fun `final result screen displays FAIL passing marks and needed to pass count for 24 of 50`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = createInMemoryDb(context)
        try {
            val repo = MainQuizRepository(db.lessonDao())
            val qs = runBlocking {
                (repo.selectQuestionsForMainQuiz(MainQuizType.LESSON_QUIZ, random = Random(1200))
                    as MainQuizSelectionResult.Success).questions
            }
            val answers = mutableMapOf<Int, Int>()
            for (i in 0 until 24) answers[i] = qs[i].correctOptionIndex
            for (i in 24 until 34) answers[i] = (qs[i].correctOptionIndex + 1) % 4

            val evaluated = repo.evaluateSubmission(MainQuizType.LESSON_QUIZ, qs, answers, 240L)

            composeTestRule.setContent {
                MainQuizResultScreen(
                    result = evaluated,
                    currentLanguage = AppLanguage.ENGLISH,
                    onLanguageChange = {},
                    onRetakeQuiz = {},
                    onReturnToMainQuiz = {}
                )
            }
            composeTestRule.waitForIdle()

            composeTestRule.onNodeWithTag("main_quiz_result_status_badge").assertIsDisplayed()
            composeTestRule.onNodeWithText("FAIL").assertIsDisplayed()
            composeTestRule.onNodeWithText("Final Score: 24/50").assertIsDisplayed()
            composeTestRule.onNodeWithText("Passing Marks: 30/50").assertIsDisplayed()
            composeTestRule.onNodeWithText("More correct answers needed to pass: 6").assertIsDisplayed()
        } finally {
            db.close()
        }
    }

    @Test
    fun `final result screen displays PASS and passing marks for 60 of 100 Full Mock Test`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = createInMemoryDb(context)
        try {
            val repo = MainQuizRepository(db.lessonDao())
            val qs = runBlocking {
                (repo.selectQuestionsForMainQuiz(MainQuizType.FULL_MOCK_TEST, random = Random(1300))
                    as MainQuizSelectionResult.Success).questions
            }
            val answers = mutableMapOf<Int, Int>()
            for (i in 0 until 60) answers[i] = qs[i].correctOptionIndex
            for (i in 60 until 80) answers[i] = (qs[i].correctOptionIndex + 1) % 4

            val evaluated = repo.evaluateSubmission(MainQuizType.FULL_MOCK_TEST, qs, answers, 540L)

            composeTestRule.setContent {
                MainQuizResultScreen(
                    result = evaluated,
                    currentLanguage = AppLanguage.ENGLISH,
                    onLanguageChange = {},
                    onRetakeQuiz = {},
                    onReturnToMainQuiz = {}
                )
            }
            composeTestRule.waitForIdle()

            composeTestRule.onNodeWithTag("main_quiz_result_status_badge").assertIsDisplayed()
            composeTestRule.onNodeWithText("PASS").assertIsDisplayed()
            composeTestRule.onNodeWithText("Final Score: 60/100").assertIsDisplayed()
            composeTestRule.onNodeWithText("Passing Marks: 60/100").assertIsDisplayed()
            assertTrue(
                "Needed-to-pass warning must not appear on PASS",
                composeTestRule.onAllNodesWithTag("main_quiz_result_needed_to_pass").fetchSemanticsNodes().isEmpty()
            )
        } finally {
            db.close()
        }
    }
}
