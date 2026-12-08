package com.example.quiz.data

import com.example.lesson.data.LessonRepository
import com.example.lesson.db.AppSettingEntity
import com.example.lesson.db.LessonDao
import com.example.lesson.model.LocalizedText
import com.example.practical.data.PracticalQuizRegistry
import com.example.quiz.model.MainQuizAttemptRecord
import com.example.quiz.model.MainQuizQuestion
import com.example.quiz.model.MainQuizSelectionResult
import com.example.quiz.model.MainQuizSource
import com.example.quiz.model.MainQuizSubmissionResult
import com.example.quiz.model.MainQuizType
import com.example.quiz.model.computeMainQuizLiveScore
import com.example.quiz.model.withBalancedOptionDistribution
import com.example.ui.screens.getPracticalChapters
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import kotlin.random.Random

/**
 * Manages question pools, fair chapter-distributed non-repeating randomization, evaluation,
 * and independent persistent attempt history for the 3 Main Quiz sections:
 * 1. LESSON QUIZ (50 questions from all 16 Lesson chapters)
 * 2. PRACTICAL QUIZ (50 questions from all 11 Practical chapters)
 * 3. FULL COPA MOCK TEST (100 questions: 50 Lesson + 50 Practical mixed randomly)
 *
 * Uses existing Room `app_settings` storage under dedicated `main_quiz_*` keys so that
 * existing Lesson and Practical chapter quiz progress and cycle histories remain 100% untouched.
 */
class MainQuizRepository(
    private val dao: LessonDao
) {

    companion object {
        const val KEY_CYCLE_LESSON = "main_quiz_used_cycle_lesson"
        const val KEY_CYCLE_PRACTICAL = "main_quiz_used_cycle_practical"
        const val KEY_CYCLE_MOCK_LESSON = "main_quiz_used_cycle_mock_lesson"
        const val KEY_CYCLE_MOCK_PRACTICAL = "main_quiz_used_cycle_mock_practical"

        const val KEY_ATTEMPTS_LESSON = "main_quiz_attempts_lesson"
        const val KEY_ATTEMPTS_PRACTICAL = "main_quiz_attempts_practical"
        const val KEY_ATTEMPTS_MOCK = "main_quiz_attempts_mock"

        const val LESSON_QUIZ_COUNT = 50
        const val PRACTICAL_QUIZ_COUNT = 50
        const val MOCK_LESSON_SLICE = 50
        const val MOCK_PRACTICAL_SLICE = 50

        private const val MAX_STORED_ATTEMPTS = 50

        fun attemptsKeyFor(quizType: MainQuizType): String = when (quizType) {
            MainQuizType.LESSON_QUIZ -> KEY_ATTEMPTS_LESSON
            MainQuizType.PRACTICAL_QUIZ -> KEY_ATTEMPTS_PRACTICAL
            MainQuizType.FULL_MOCK_TEST -> KEY_ATTEMPTS_MOCK
        }
    }

    /**
     * Collects all existing Lesson questions across all 16 Lesson chapters without modifying them.
     */
    fun getAllLessonQuestions(): List<MainQuizQuestion> {
        val chapters = LessonRepository.getAllChapters()
        val result = mutableListOf<MainQuizQuestion>()
        val seenIds = mutableSetOf<String>()

        chapters.forEach { chapter ->
            chapter.questionBank.forEach { q ->
                val uid = "lesson_ch${chapter.id}_${q.id}"
                if (seenIds.add(uid)) {
                    result.add(
                        MainQuizQuestion(
                            uniqueId = uid,
                            source = MainQuizSource.LESSON,
                            chapterNumber = chapter.chapterNumber,
                            chapterTitle = chapter.title,
                            questionText = q.questionText,
                            options = q.options,
                            correctOptionIndex = q.correctOptionIndex,
                            explanation = q.explanation
                        )
                    )
                }
            }
        }
        return result
    }

    /**
     * Collects all existing Practical questions across all 11 Practical chapters without modifying them.
     */
    fun getAllPracticalQuestions(): List<MainQuizQuestion> {
        val chapterTitleById = getPracticalChapters().associateBy({ it.id }, { it.title })
        val result = mutableListOf<MainQuizQuestion>()
        val seenIds = mutableSetOf<String>()

        for (chapterNum in 1..11) {
            val bank = PracticalQuizRegistry.getQuestionBank(chapterNum)
            val title = chapterTitleById[chapterNum] ?: LocalizedText(
                en = "Practical Chapter $chapterNum",
                hi = "प्रैक्टिकल अध्याय $chapterNum",
                gu = "પ્રેક્ટિકલ પ્રકરણ $chapterNum"
            )
            bank.forEach { q ->
                val uid = "practical_ch${chapterNum}_q${q.id}"
                if (seenIds.add(uid)) {
                    result.add(
                        MainQuizQuestion(
                            uniqueId = uid,
                            source = MainQuizSource.PRACTICAL,
                            chapterNumber = chapterNum,
                            chapterTitle = title,
                            questionText = q.question,
                            options = q.options,
                            correctOptionIndex = q.correctAnswerIndex,
                            explanation = q.explanation
                        )
                    )
                }
            }
        }
        return result
    }

    /**
     * Selects questions for one of the 3 Main Quiz sections using persistent non-repeating cycle
     * tracking, fair round-robin chapter distribution, and balanced option shuffling.
     *
     * Never invents or duplicates questions if a source bank is smaller than required; returns
     * [MainQuizSelectionResult.InsufficientQuestions] instead.
     */
    suspend fun selectQuestionsForMainQuiz(
        quizType: MainQuizType,
        lessonPool: List<MainQuizQuestion> = getAllLessonQuestions(),
        practicalPool: List<MainQuizQuestion> = getAllPracticalQuestions(),
        random: Random = Random.Default
    ): MainQuizSelectionResult {
        return when (quizType) {
            MainQuizType.LESSON_QUIZ -> {
                val required = LESSON_QUIZ_COUNT
                if (lessonPool.size < required) {
                    return MainQuizSelectionResult.InsufficientQuestions(
                        quizType = quizType,
                        requiredCount = required,
                        availableCount = lessonPool.size,
                        detailMessage = LocalizedText(
                            en = "Lesson Quiz requires $required questions, but only ${lessonPool.size} Lesson questions are currently available.",
                            hi = "लेसन क्विज़ के लिए $required प्रश्न आवश्यक हैं, लेकिन वर्तमान में केवल ${lessonPool.size} लेसन प्रश्न उपलब्ध हैं।",
                            gu = "લેસન ક્વિઝ માટે $required પ્રશ્નો જરૂરી છે, પરંતુ હાલમાં માત્ર ${lessonPool.size} લેસન પ્રશ્નો ઉપલબ્ધ છે."
                        )
                    )
                }
                val selected = selectFairByCycle(
                    settingKey = KEY_CYCLE_LESSON,
                    pool = lessonPool,
                    count = required,
                    random = random
                ).shuffled(random).withBalancedOptionDistribution(random)
                MainQuizSelectionResult.Success(selected)
            }

            MainQuizType.PRACTICAL_QUIZ -> {
                val required = PRACTICAL_QUIZ_COUNT
                if (practicalPool.size < required) {
                    return MainQuizSelectionResult.InsufficientQuestions(
                        quizType = quizType,
                        requiredCount = required,
                        availableCount = practicalPool.size,
                        detailMessage = LocalizedText(
                            en = "Practical Quiz requires $required questions, but only ${practicalPool.size} Practical questions are currently available.",
                            hi = "प्रैक्टिकल क्विज़ के लिए $required प्रश्न आवश्यक हैं, लेकिन वर्तमान में केवल ${practicalPool.size} प्रैक्टिकल प्रश्न उपलब्ध हैं।",
                            gu = "પ્રેક્ટિકલ ક્વિઝ માટે $required પ્રશ્નો જરૂરી છે, પરંતુ હાલમાં માત્ર ${practicalPool.size} પ્રેક્ટિકલ પ્રશ્નો ઉપલબ્ધ છે."
                        )
                    )
                }
                val selected = selectFairByCycle(
                    settingKey = KEY_CYCLE_PRACTICAL,
                    pool = practicalPool,
                    count = required,
                    random = random
                ).shuffled(random).withBalancedOptionDistribution(random)
                MainQuizSelectionResult.Success(selected)
            }

            MainQuizType.FULL_MOCK_TEST -> {
                if (lessonPool.size < MOCK_LESSON_SLICE || practicalPool.size < MOCK_PRACTICAL_SLICE) {
                    val availableTotal = lessonPool.size.coerceAtMost(MOCK_LESSON_SLICE) +
                        practicalPool.size.coerceAtMost(MOCK_PRACTICAL_SLICE)
                    return MainQuizSelectionResult.InsufficientQuestions(
                        quizType = quizType,
                        requiredCount = MOCK_LESSON_SLICE + MOCK_PRACTICAL_SLICE,
                        availableCount = availableTotal,
                        detailMessage = LocalizedText(
                            en = "Full COPA Mock Test requires $MOCK_LESSON_SLICE Lesson and $MOCK_PRACTICAL_SLICE Practical questions (100 total). Currently available: ${lessonPool.size} Lesson, ${practicalPool.size} Practical.",
                            hi = "फुल कोपा मॉक टेस्ट के लिए $MOCK_LESSON_SLICE लेसन और $MOCK_PRACTICAL_SLICE प्रैक्टिकल प्रश्न (कुल 100) आवश्यक हैं। वर्तमान में उपलब्ध: ${lessonPool.size} लेसन, ${practicalPool.size} प्रैक्टिकल।",
                            gu = "ફુલ કોપા મોક ટેસ્ટ માટે $MOCK_LESSON_SLICE લેસન અને $MOCK_PRACTICAL_SLICE પ્રેક્ટિકલ પ્રશ્નો (કુલ 100) જરૂરી છે. હાલમાં ઉપલબ્ધ: ${lessonPool.size} લેસન, ${practicalPool.size} પ્રેક્ટિકલ."
                        )
                    )
                }
                val lessonSlice = selectFairByCycle(
                    settingKey = KEY_CYCLE_MOCK_LESSON,
                    pool = lessonPool,
                    count = MOCK_LESSON_SLICE,
                    random = random
                )
                val practicalSlice = selectFairByCycle(
                    settingKey = KEY_CYCLE_MOCK_PRACTICAL,
                    pool = practicalPool,
                    count = MOCK_PRACTICAL_SLICE,
                    random = random
                )
                // Combine and shuffle all 100 questions together so Lesson and Practical questions are mixed
                val mixed100 = (lessonSlice + practicalSlice)
                    .shuffled(random)
                    .withBalancedOptionDistribution(random)
                MainQuizSelectionResult.Success(mixed100)
            }
        }
    }

    /**
     * Cycle-aware fair chapter-distributed selector.
     * Prioritizes unused questions across chapters in round-robin order until the bank is exhausted,
     * then fills any remainder from previously used questions and starts a fresh cycle while
     * recording the just-shown questions to prevent immediate consecutive overlap.
     */
    private suspend fun selectFairByCycle(
        settingKey: String,
        pool: List<MainQuizQuestion>,
        count: Int,
        random: Random
    ): List<MainQuizQuestion> {
        val validIds = pool.map { it.uniqueId }.toSet()
        val usedRaw = dao.getSettingDirect(settingKey) ?: ""
        val usedIds = if (usedRaw.isBlank()) {
            emptySet()
        } else {
            usedRaw.split(",").filter { it.isNotBlank() && it in validIds }.toSet()
        }

        val unusedPool = pool.filter { it.uniqueId !in usedIds }
        val selected: List<MainQuizQuestion>

        if (unusedPool.size >= count) {
            selected = drawFairlyAcrossChapters(unusedPool, count, random)
            val newUsedIds = (usedIds + selected.map { it.uniqueId }).toList()
            dao.saveSetting(AppSettingEntity(settingKey, newUsedIds.joinToString(",")))
        } else {
            val neededFromUsed = count - unusedPool.size
            val previouslyUsedPool = pool.filter { it.uniqueId in usedIds }
            val pickedFromUsed = drawFairlyAcrossChapters(previouslyUsedPool, neededFromUsed, random)
            selected = (unusedPool + pickedFromUsed).distinctBy { it.uniqueId }

            // Bank exhausted; begin a fresh cycle seeded with the current attempt's questions
            val nextCycleUsed = selected.map { it.uniqueId }
            dao.saveSetting(AppSettingEntity(settingKey, nextCycleUsed.joinToString(",")))
        }

        return selected
    }

    /**
     * Round-robin selection across chapters so every available chapter gets fair representation
     * rather than letting larger chapters dominate.
     */
    private fun drawFairlyAcrossChapters(
        pool: List<MainQuizQuestion>,
        count: Int,
        random: Random
    ): List<MainQuizQuestion> {
        if (pool.size <= count) return pool.shuffled(random)

        val buckets = pool
            .groupBy { it.chapterNumber }
            .mapValues { (_, qs) -> qs.shuffled(random).toMutableList() }
            .toMutableMap()

        val chapterOrder = buckets.keys.shuffled(random).toMutableList()
        val picked = mutableListOf<MainQuizQuestion>()

        while (picked.size < count && chapterOrder.isNotEmpty()) {
            val iterator = chapterOrder.iterator()
            while (iterator.hasNext() && picked.size < count) {
                val chapterNum = iterator.next()
                val chapterQueue = buckets[chapterNum]
                if (chapterQueue.isNullOrEmpty()) {
                    iterator.remove()
                } else {
                    picked.add(chapterQueue.removeAt(0))
                    if (chapterQueue.isEmpty()) {
                        iterator.remove()
                    }
                }
            }
            // Shuffle chapter traversal order on each new round for extra fairness on partial final rounds
            chapterOrder.shuffle(random)
        }

        return picked
    }

    /**
     * Evaluates a completed Main Quiz attempt cleanly and computes all required metrics.
     */
    fun evaluateSubmission(
        quizType: MainQuizType,
        questions: List<MainQuizQuestion>,
        selectedAnswers: Map<Int, Int>,
        timeTakenSeconds: Long,
        timestamp: Long = System.currentTimeMillis()
    ): MainQuizSubmissionResult {
        val live = computeMainQuizLiveScore(questions, selectedAnswers)
        val total = live.totalQuestions
        val percentage = live.percentage
        val requiredToPass = quizType.passingMarksFor(total)
        val passed = total > 0 && live.correctAnswers >= requiredToPass

        val record = MainQuizAttemptRecord(
            id = timestamp,
            quizType = quizType,
            totalQuestions = total,
            attemptedQuestions = live.attemptedQuestions,
            unattemptedQuestions = live.remainingQuestions,
            correctAnswers = live.correctAnswers,
            wrongAnswers = live.wrongAnswers,
            percentage = percentage,
            passed = passed,
            timeTakenSeconds = timeTakenSeconds.coerceAtLeast(0L),
            timestamp = timestamp,
            passingMarks = requiredToPass
        )

        return MainQuizSubmissionResult(
            attemptRecord = record,
            questions = questions,
            selectedAnswers = selectedAnswers.toMap(),
            lessonCorrectCount = live.lessonCorrectCount,
            lessonTotalCount = live.lessonTotalCount,
            practicalCorrectCount = live.practicalCorrectCount,
            practicalTotalCount = live.practicalTotalCount
        )
    }

    /**
     * Persists quiz history EXCLUSIVELY for Full COPA Mock Test attempts in Room `app_settings`.
     * Lesson Quiz and Practical Quiz attempts are intentionally NOT saved to quiz history.
     */
    suspend fun saveAttemptRecord(record: MainQuizAttemptRecord) {
        if (record.quizType != MainQuizType.FULL_MOCK_TEST) {
            return
        }
        val key = KEY_ATTEMPTS_MOCK
        val existing = parseAttemptList(dao.getSettingDirect(key), MainQuizType.FULL_MOCK_TEST)
            .filter { it.quizType == MainQuizType.FULL_MOCK_TEST }
        val updated = (listOf(record) + existing).take(MAX_STORED_ATTEMPTS)
        dao.saveSetting(AppSettingEntity(key, serializeAttemptList(updated)))
    }

    /**
     * Clears any legacy non-Mock quiz history keys so Lesson Quiz or Practical Quiz attempts
     * never remain stored or leak into any history view.
     */
    suspend fun clearNonMockAttemptHistory() {
        dao.saveSetting(AppSettingEntity(KEY_ATTEMPTS_LESSON, ""))
        dao.saveSetting(AppSettingEntity(KEY_ATTEMPTS_PRACTICAL, ""))
    }

    /**
     * Loads saved attempts directly. Quiz history is strictly restricted to Full COPA Mock Test;
     * Lesson Quiz and Practical Quiz always return an empty list.
     */
    suspend fun getAttemptHistoryDirect(quizType: MainQuizType): List<MainQuizAttemptRecord> {
        if (quizType != MainQuizType.FULL_MOCK_TEST) {
            return emptyList()
        }
        val raw = dao.getSettingDirect(KEY_ATTEMPTS_MOCK)
        return parseAttemptList(raw, MainQuizType.FULL_MOCK_TEST)
            .filter { it.quizType == MainQuizType.FULL_MOCK_TEST }
    }

    /**
     * Observes saved attempts reactively from Room. Strictly emits Full COPA Mock Test history only;
     * Lesson Quiz and Practical Quiz always emit an empty list.
     */
    fun observeAttemptHistory(quizType: MainQuizType): Flow<List<MainQuizAttemptRecord>> {
        if (quizType != MainQuizType.FULL_MOCK_TEST) {
            return flowOf(emptyList())
        }
        return dao.getSetting(KEY_ATTEMPTS_MOCK).map { entity ->
            parseAttemptList(entity?.value, MainQuizType.FULL_MOCK_TEST)
                .filter { it.quizType == MainQuizType.FULL_MOCK_TEST }
        }
    }

    private fun serializeAttemptList(list: List<MainQuizAttemptRecord>): String {
        val arr = JSONArray()
        list.forEach { r ->
            val obj = JSONObject()
            obj.put("id", r.id)
            obj.put("type", r.quizType.id)
            obj.put("total", r.totalQuestions)
            obj.put("attempted", r.attemptedQuestions)
            obj.put("unattempted", r.unattemptedQuestions)
            obj.put("correct", r.correctAnswers)
            obj.put("wrong", r.wrongAnswers)
            obj.put("pct", r.percentage.toDouble())
            obj.put("passed", r.passed)
            obj.put("passingMarks", r.passingMarks)
            obj.put("timeSec", r.timeTakenSeconds)
            obj.put("ts", r.timestamp)
            arr.put(obj)
        }
        return arr.toString()
    }

    private fun parseAttemptList(raw: String?, fallbackType: MainQuizType): List<MainQuizAttemptRecord> {
        if (raw.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            val result = mutableListOf<MainQuizAttemptRecord>()
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val typeStr = obj.optString("type", fallbackType.id)
                val type = MainQuizType.entries.find { it.id == typeStr } ?: fallbackType
                val total = obj.optInt("total", type.requiredQuestions)
                result.add(
                    MainQuizAttemptRecord(
                        id = obj.optLong("id", 0L),
                        quizType = type,
                        totalQuestions = total,
                        attemptedQuestions = obj.optInt("attempted", 0),
                        unattemptedQuestions = obj.optInt("unattempted", 0),
                        correctAnswers = obj.optInt("correct", 0),
                        wrongAnswers = obj.optInt("wrong", 0),
                        percentage = obj.optDouble("pct", 0.0).toFloat(),
                        passed = obj.optBoolean("passed", false),
                        timeTakenSeconds = obj.optLong("timeSec", 0L),
                        timestamp = obj.optLong("ts", 0L),
                        passingMarks = obj.optInt("passingMarks", type.passingMarksFor(total))
                    )
                )
            }
            result
        } catch (_: Exception) {
            emptyList()
        }
    }
}
