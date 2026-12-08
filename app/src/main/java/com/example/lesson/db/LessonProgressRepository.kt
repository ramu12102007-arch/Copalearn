package com.example.lesson.db

import com.example.data.LanguagePreferences
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.Question
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.withBalancedOptionDistribution
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LessonProgressRepository(
    private val dao: LessonDao,
    private val languagePreferences: LanguagePreferences
) {

    val allCompletedTopics: Flow<List<TopicProgressEntity>> = dao.getAllCompletedTopics()

    val allTestAttempts: Flow<List<TestAttemptEntity>> = dao.getAllTestAttempts()

    val selectedLanguage: Flow<AppLanguage> = languagePreferences.languageFlow
    val isTestingMode: Flow<Boolean> = languagePreferences.testingModeFlow

    val unlockedChapterIds: Flow<Set<Int>> = dao.getUnlockedChapterIds().map { ids ->
        // Chapter 1 is always unlocked by default
        (ids + 1).toSet()
    }

    suspend fun unlockChapter(chapterId: Int) {
        dao.unlockChapter(UnlockedChapterEntity(chapterId = chapterId))
    }

    suspend fun saveSelectedLanguage(language: AppLanguage) {
        languagePreferences.saveLanguage(language)
    }

    suspend fun saveTestingMode(enabled: Boolean) {
        languagePreferences.saveTestingMode(enabled)
    }

    suspend fun markTopicCompleted(chapterId: Int, topicId: String) {
        dao.markTopicCompleted(TopicProgressEntity(chapterId = chapterId, topicId = topicId))
    }

    suspend fun unmarkTopicCompleted(chapterId: Int, topicId: String) {
        dao.unmarkTopicCompleted(chapterId, topicId)
    }

    suspend fun saveTestAttempt(
        chapterId: Int,
        score: Int,
        totalQuestions: Int = 15,
        percentage: Float,
        passed: Boolean
    ): Long {
        val entity = TestAttemptEntity(
            chapterId = chapterId,
            score = score,
            totalQuestions = totalQuestions,
            percentage = percentage,
            passed = passed
        )
        val id = dao.saveTestAttempt(entity)

        // Mandatory Passing Rule: If student scores >= 80% passing, unlock next chapter permanently
        if (passed && chapterId < 16) {
            unlockChapter(chapterId + 1)
        }

        return id
    }

    fun getAttemptsForChapter(chapterId: Int): Flow<List<TestAttemptEntity>> {
        return dao.getTestAttemptsForChapter(chapterId)
    }

    fun getLatestAttemptForChapter(chapterId: Int): Flow<TestAttemptEntity?> {
        return dao.getLatestTestAttemptForChapter(chapterId)
    }

    /**
     * Shared non-repeating quiz question selection algorithm used by both Lesson and Practical quizzes.
     *
     * Behavior:
     * - Persists used question IDs in Room [app_settings] under [settingKey] so history survives app restarts.
     * - Prioritizes unused questions for every new attempt until the bank is exhausted.
     * - Never duplicates a question within the same attempt.
     * - When fewer than [attemptQuestionsCount] unused questions remain, includes all remaining unused
     *   questions plus a randomized fill from previously used questions, and records the selected questions
     *   as the start of the new cycle so the very next attempt also avoids repeating the just-shown questions.
     * - If the bank size is <= [attemptQuestionsCount], returns all available questions in randomized order.
     */
    suspend fun <T> selectQuestionsByCycle(
        settingKey: String,
        allQuestions: List<T>,
        attemptQuestionsCount: Int,
        idSelector: (T) -> String,
        random: kotlin.random.Random = kotlin.random.Random.Default
    ): List<T> {
        if (allQuestions.isEmpty()) return emptyList()
        if (allQuestions.size <= attemptQuestionsCount) {
            return allQuestions.shuffled(random)
        }

        val validIds = allQuestions.map(idSelector).toSet()
        val usedRaw = dao.getSettingDirect(settingKey) ?: ""
        val usedIds = if (usedRaw.isBlank()) {
            emptyList()
        } else {
            usedRaw.split(",").filter { it.isNotBlank() && it in validIds }.distinct()
        }

        val unusedQuestions = allQuestions.filter { idSelector(it) !in usedIds }

        val selected: List<T>

        if (unusedQuestions.size >= attemptQuestionsCount) {
            val picked = unusedQuestions.shuffled(random).take(attemptQuestionsCount)
            selected = picked.shuffled(random)
            val newUsedIds = (usedIds + picked.map(idSelector)).distinct()
            dao.saveSetting(AppSettingEntity(settingKey, newUsedIds.joinToString(",")))
        } else {
            // Include all remaining unused questions and fill remainder from previously used pool
            val neededFromUsed = attemptQuestionsCount - unusedQuestions.size
            val previouslyUsedPool = allQuestions.filter { idSelector(it) in usedIds }
            val pickedFromUsed = previouslyUsedPool.shuffled(random).take(neededFromUsed)
            selected = (unusedQuestions + pickedFromUsed).shuffled(random)

            // Bank exhausted; begin a fresh cycle tracking the questions just shown in this attempt
            // so the next attempt minimizes consecutive overlap.
            val nextCycleUsedIds = selected.map(idSelector).distinct()
            dao.saveSetting(AppSettingEntity(settingKey, nextCycleUsedIds.joinToString(",")))
        }

        return selected
    }

    /**
     * Selects questions for a Lesson chapter quiz attempt using persistent cycle tracking.
     */
    suspend fun selectQuestionsForQuiz(
        chapterId: Int,
        allQuestions: List<Question>,
        attemptQuestionsCount: Int = if (chapterId == 1) 15 else 20
    ): List<Question> = selectQuestionsByCycle(
        settingKey = "used_questions_cycle_$chapterId",
        allQuestions = allQuestions,
        attemptQuestionsCount = attemptQuestionsCount,
        idSelector = { it.id }
    )

    /**
     * Selects questions for a Practical chapter quiz attempt using the exact same persistent cycle
     * tracking logic as the Lesson quiz system, stored separately per Practical chapter, and
     * shuffles answer options with balanced A/B/C/D distribution.
     */
    suspend fun selectPracticalQuestionsForQuiz(
        chapterNumber: Int,
        allQuestions: List<PracticalQuizQuestion>,
        attemptQuestionsCount: Int = 12,
        random: kotlin.random.Random = kotlin.random.Random.Default
    ): List<PracticalQuizQuestion> {
        val selected = selectQuestionsByCycle(
            settingKey = "used_practical_questions_cycle_$chapterNumber",
            allQuestions = allQuestions,
            attemptQuestionsCount = attemptQuestionsCount,
            idSelector = { it.id.toString() },
            random = random
        )
        return selected.withBalancedOptionDistribution(random)
    }
}
