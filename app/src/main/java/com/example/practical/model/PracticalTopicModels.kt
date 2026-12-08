package com.example.practical.model

import com.example.lesson.model.LocalizedText

data class PracticalTopic(
    val id: Int,
    val topicNumber: String,
    val title: LocalizedText,
    val shortDescription: LocalizedText,
    val aim: LocalizedText,
    val learningObjectives: List<LocalizedText>,
    val requirements: List<LocalizedText>,
    val introduction: LocalizedText,
    val detailedExplanation: List<PracticalExplanationSection>,
    val procedureSteps: List<PracticalProcedureStep>,
    val imageAssetPath: String,
    val imageCaption: LocalizedText,
    val observationTable: PracticalObservationTable? = null,
    val precautions: List<LocalizedText>,
    val result: LocalizedText,
    val vivaQuestions: List<PracticalVivaQuestion>,
    val importantPoints: List<LocalizedText>,
    val dosAndDonts: List<Pair<LocalizedText, LocalizedText>> = emptyList(),
    val isDestructiveOperation: Boolean = false,
    val destructiveWarning: LocalizedText? = null
)

data class PracticalExplanationSection(
    val heading: LocalizedText,
    val content: LocalizedText,
    val bulletPoints: List<LocalizedText> = emptyList(),
    val imageAssetPath: String? = null,
    val imageCaption: LocalizedText? = null
)

data class PracticalProcedureStep(
    val stepNumber: Int,
    val actionTitle: LocalizedText,
    val description: LocalizedText,
    val tipOrNote: LocalizedText? = null
)

data class PracticalObservationTable(
    val title: LocalizedText,
    val headers: List<LocalizedText>,
    val rows: List<List<LocalizedText>>
)

data class PracticalVivaQuestion(
    val id: Int,
    val question: LocalizedText,
    val answer: LocalizedText,
    val category: LocalizedText? = null
)

data class PracticalQuizQuestion(
    val id: Int,
    val topicId: Int,
    val question: LocalizedText,
    val options: List<LocalizedText>,
    val correctAnswerIndex: Int,
    val explanation: LocalizedText
)

/**
 * Creates a copy of PracticalQuizQuestion with options rearranged so that the correct answer
 * is placed at [targetIndex] while keeping the answer key strictly mapped to the correct option.
 */
fun PracticalQuizQuestion.withBalancedOptions(targetIndex: Int, random: kotlin.random.Random = kotlin.random.Random.Default): PracticalQuizQuestion {
    if (this.options.size != 4 || targetIndex !in 0..3) return this
    val correctOpt = this.options.getOrElse(this.correctAnswerIndex) { this.options.first() }
    val distractors = this.options.filterIndexed { index, _ -> index != this.correctAnswerIndex }.shuffled(random)
    if (distractors.size != 3) return this

    val newOptions = mutableListOf<LocalizedText>()
    var distractorIdx = 0
    for (i in 0..3) {
        if (i == targetIndex) {
            newOptions.add(correctOpt)
        } else {
            newOptions.add(distractors[distractorIdx++])
        }
    }
    return this.copy(
        options = newOptions,
        correctAnswerIndex = targetIndex
    )
}

/**
 * Balances correct answer positions across A (0), B (1), C (2), and D (3) evenly across the quiz session.
 */
fun List<PracticalQuizQuestion>.withBalancedOptionDistribution(random: kotlin.random.Random = kotlin.random.Random.Default): List<PracticalQuizQuestion> {
    if (isEmpty()) return this
    val targets = com.example.lesson.model.generateBalancedTargets(size, random)
    return this.mapIndexed { idx, q ->
        q.withBalancedOptions(targets[idx], random)
    }
}
