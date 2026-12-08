package com.example.quiz.model

import com.example.lesson.model.AppLanguage
import com.example.lesson.model.LocalizedText
import com.example.lesson.model.generateBalancedTargets
import java.util.Locale
import kotlin.math.ceil
import kotlin.random.Random

enum class MainQuizSource {
    LESSON,
    PRACTICAL
}

enum class MainQuizType(
    val id: String,
    val requiredQuestions: Int,
    val passingPercent: Int = 60,
    val passingMarks: Int
) {
    LESSON_QUIZ(id = "lesson", requiredQuestions = 50, passingPercent = 60, passingMarks = 30),
    PRACTICAL_QUIZ(id = "practical", requiredQuestions = 50, passingPercent = 60, passingMarks = 30),
    FULL_MOCK_TEST(id = "mock", requiredQuestions = 100, passingPercent = 60, passingMarks = 60);

    val passingMarksDisplay: String
        get() = "$passingMarks/$requiredQuestions"

    fun passingMarksFor(totalQuestions: Int): Int {
        return if (totalQuestions == requiredQuestions) {
            passingMarks
        } else {
            ceil(totalQuestions * (passingPercent / 100f)).toInt()
        }
    }

    fun displayTitle(language: AppLanguage): String = when (this) {
        LESSON_QUIZ -> when (language) {
            AppLanguage.HINDI -> "लेसन क्विज़ (LESSON QUIZ)"
            AppLanguage.GUJARATI -> "લેસન ક્વિઝ (LESSON QUIZ)"
            AppLanguage.ENGLISH -> "LESSON QUIZ"
        }
        PRACTICAL_QUIZ -> when (language) {
            AppLanguage.HINDI -> "प्रैक्टिकल क्विज़ (PRACTICAL QUIZ)"
            AppLanguage.GUJARATI -> "પ્રેક્ટિકલ ક્વિઝ (PRACTICAL QUIZ)"
            AppLanguage.ENGLISH -> "PRACTICAL QUIZ"
        }
        FULL_MOCK_TEST -> when (language) {
            AppLanguage.HINDI -> "फुल कोपा मॉक टेस्ट (FULL COPA MOCK TEST)"
            AppLanguage.GUJARATI -> "ફુલ કોપા મોક ટેસ્ટ (FULL COPA MOCK TEST)"
            AppLanguage.ENGLISH -> "FULL COPA MOCK TEST"
        }
    }

    fun shortTitle(language: AppLanguage): String = when (this) {
        LESSON_QUIZ -> when (language) {
            AppLanguage.HINDI -> "लेसन क्विज़"
            AppLanguage.GUJARATI -> "લેસન ક્વિઝ"
            AppLanguage.ENGLISH -> "LESSON QUIZ"
        }
        PRACTICAL_QUIZ -> when (language) {
            AppLanguage.HINDI -> "प्रैक्टिकल क्विज़"
            AppLanguage.GUJARATI -> "પ્રેક્ટિકલ ક્વિઝ"
            AppLanguage.ENGLISH -> "PRACTICAL QUIZ"
        }
        FULL_MOCK_TEST -> when (language) {
            AppLanguage.HINDI -> "फुल कोपा मॉक टेस्ट"
            AppLanguage.GUJARATI -> "ફુલ કોપા મોક ટેસ્ટ"
            AppLanguage.ENGLISH -> "FULL COPA MOCK TEST"
        }
    }

    fun subtitle(language: AppLanguage): String = when (this) {
        LESSON_QUIZ -> when (language) {
            AppLanguage.HINDI -> "50 प्रश्न • सभी 16 लेसन अध्यायों से"
            AppLanguage.GUJARATI -> "50 પ્રશ્નો • તમામ 16 લેસન પ્રકરણોમાંથી"
            AppLanguage.ENGLISH -> "50 Questions • All 16 Lesson Chapters"
        }
        PRACTICAL_QUIZ -> when (language) {
            AppLanguage.HINDI -> "50 प्रश्न • सभी 11 प्रैक्टिकल अध्यायों से"
            AppLanguage.GUJARATI -> "50 પ્રશ્નો • તમામ 11 પ્રેક્ટિકલ પ્રકરણોમાંથી"
            AppLanguage.ENGLISH -> "50 Questions • All 11 Practical Chapters"
        }
        FULL_MOCK_TEST -> when (language) {
            AppLanguage.HINDI -> "100 प्रश्न • 50 लेसन + 50 प्रैक्टिकल (मिश्रित)"
            AppLanguage.GUJARATI -> "100 પ્રશ્નો • 50 લેસન + 50 પ્રેક્ટિકલ (મિશ્રિત)"
            AppLanguage.ENGLISH -> "100 Questions • 50 Lesson + 50 Practical"
        }
    }
}

data class MainQuizQuestion(
    val uniqueId: String,
    val source: MainQuizSource,
    val chapterNumber: Int,
    val chapterTitle: LocalizedText,
    val questionText: LocalizedText,
    val options: List<LocalizedText>,
    val correctOptionIndex: Int,
    val explanation: LocalizedText
)

sealed interface MainQuizSelectionResult {
    data class Success(val questions: List<MainQuizQuestion>) : MainQuizSelectionResult
    data class InsufficientQuestions(
        val quizType: MainQuizType,
        val requiredCount: Int,
        val availableCount: Int,
        val detailMessage: LocalizedText
    ) : MainQuizSelectionResult
}

data class MainQuizAttemptRecord(
    val id: Long = System.currentTimeMillis(),
    val quizType: MainQuizType,
    val totalQuestions: Int,
    val attemptedQuestions: Int,
    val unattemptedQuestions: Int,
    val correctAnswers: Int,
    val wrongAnswers: Int,
    val percentage: Float,
    val passed: Boolean,
    val timeTakenSeconds: Long,
    val timestamp: Long = System.currentTimeMillis(),
    val passingMarks: Int = quizType.passingMarksFor(totalQuestions)
) {
    val moreCorrectNeededToPass: Int
        get() = (passingMarks - correctAnswers).coerceAtLeast(0)
}

data class MainQuizSubmissionResult(
    val attemptRecord: MainQuizAttemptRecord,
    val questions: List<MainQuizQuestion>,
    val selectedAnswers: Map<Int, Int>,
    val lessonCorrectCount: Int = 0,
    val lessonTotalCount: Int = 0,
    val practicalCorrectCount: Int = 0,
    val practicalTotalCount: Int = 0
)

/**
 * Single source of truth for live and final Main Quiz scoring across all 3 sections
 * (Lesson Quiz, Practical Quiz, and Full COPA Mock Test).
 *
 * - Each question index can contribute at most once (keyed by question index in [selectedAnswers]).
 * - Unanswered questions are counted strictly in [remainingQuestions] and never as wrong.
 * - Live Score is ALWAYS Correct Answers / Total Questions (never / Attempted Questions).
 */
data class MainQuizLiveScore(
    val totalQuestions: Int,
    val attemptedQuestions: Int,
    val correctAnswers: Int,
    val wrongAnswers: Int,
    val remainingQuestions: Int,
    val lessonCorrectCount: Int = 0,
    val lessonTotalCount: Int = 0,
    val practicalCorrectCount: Int = 0,
    val practicalTotalCount: Int = 0
) {
    /** Formatted live score string e.g. "19/50" or "45/100" (always Correct / Total). */
    val liveScoreDisplay: String
        get() = "$correctAnswers/$totalQuestions"

    /** Exact percentage: (Correct Answers / Total Questions) * 100. */
    val percentage: Float
        get() = if (totalQuestions > 0) (correctAnswers.toFloat() / totalQuestions.toFloat()) * 100f else 0f
}

fun computeMainQuizLiveScore(
    questions: List<MainQuizQuestion>,
    selectedAnswers: Map<Int, Int>
): MainQuizLiveScore {
    val total = questions.size
    var attempted = 0
    var correct = 0
    var wrong = 0
    var lessonTotal = 0
    var lessonCorrect = 0
    var practicalTotal = 0
    var practicalCorrect = 0

    questions.forEachIndexed { index, q ->
        if (q.source == MainQuizSource.LESSON) lessonTotal++ else practicalTotal++
        val chosen = selectedAnswers[index]
        if (chosen != null) {
            attempted++
            if (chosen == q.correctOptionIndex) {
                correct++
                if (q.source == MainQuizSource.LESSON) lessonCorrect++ else practicalCorrect++
            } else {
                wrong++
            }
        }
    }

    val remaining = (total - attempted).coerceAtLeast(0)
    return MainQuizLiveScore(
        totalQuestions = total,
        attemptedQuestions = attempted,
        correctAnswers = correct,
        wrongAnswers = wrong,
        remainingQuestions = remaining,
        lessonCorrectCount = lessonCorrect,
        lessonTotalCount = lessonTotal,
        practicalCorrectCount = practicalCorrect,
        practicalTotalCount = practicalTotal
    )
}

/**
 * Independently shuffles options of a [MainQuizQuestion] and places the correct option at
 * [targetIndex] while keeping [correctOptionIndex] strictly mapped to the true correct answer.
 */
fun MainQuizQuestion.withBalancedOptions(
    targetIndex: Int,
    random: Random = Random.Default
): MainQuizQuestion {
    if (options.size != 4 || targetIndex !in 0..3 || correctOptionIndex !in 0..3) return this
    val correctOption = options[correctOptionIndex]
    val distractors = options.filterIndexed { index, _ -> index != correctOptionIndex }.shuffled(random)
    if (distractors.size != 3) return this

    val newOptions = mutableListOf<LocalizedText>()
    var distractorCursor = 0
    for (i in 0..3) {
        if (i == targetIndex) {
            newOptions.add(correctOption)
        } else {
            newOptions.add(distractors[distractorCursor++])
        }
    }

    val isGenericExplanation = explanation.en.startsWith("Option ") &&
        explanation.en.endsWith(" is the correct answer.")
    val updatedExplanation = if (isGenericExplanation) {
        LocalizedText(
            en = "Option ${targetIndex + 1} is the correct answer.",
            hi = "विकल्प ${targetIndex + 1} सही उत्तर है।",
            gu = "વિકલ્પ ${targetIndex + 1} સાચો જવાબ છે."
        )
    } else {
        explanation
    }

    return copy(
        options = newOptions,
        correctOptionIndex = targetIndex,
        explanation = updatedExplanation
    )
}

/**
 * Shuffles options independently for every question in the list while balancing correct option
 * positions across A (0), B (1), C (2), and D (3) without clustering.
 */
fun List<MainQuizQuestion>.withBalancedOptionDistribution(
    random: Random = Random.Default
): List<MainQuizQuestion> {
    if (isEmpty()) return this
    val targets = generateBalancedTargets(size, random)
    return mapIndexed { index, question ->
        question.withBalancedOptions(targets[index], random)
    }
}

fun formatQuizDuration(totalSeconds: Long): String {
    val safeSeconds = totalSeconds.coerceAtLeast(0L)
    val hours = safeSeconds / 3600
    val minutes = (safeSeconds % 3600) / 60
    val seconds = safeSeconds % 60
    return if (hours > 0) {
        String.format(Locale.US, "%02d:%02d:%02d", hours, minutes, seconds)
    } else {
        String.format(Locale.US, "%02d:%02d", minutes, seconds)
    }
}
