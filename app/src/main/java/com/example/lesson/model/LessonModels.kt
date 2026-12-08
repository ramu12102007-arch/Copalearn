package com.example.lesson.model

data class KeyTerm(
    val term: LocalizedText,
    val definition: LocalizedText
)

data class LessonTopic(
    val id: String,
    val chapterId: Int,
    val topicNumber: Int,
    val title: LocalizedText,
    val introduction: LocalizedText = LocalizedText("", "", ""),
    val explanation: LocalizedText,
    val importantPoints: LocalizedList,
    val realLifeExample: LocalizedText,
    val keyTerms: List<KeyTerm> = emptyList(),
    val keyTakeaways: LocalizedList = LocalizedList(emptyList(), emptyList(), emptyList()),
    val visualBadge: String = "safety",
    val imageUrl: String? = null,
    val imageCaption: LocalizedText? = null,
    val diagramType: String? = null
)

data class Question(
    val id: String,
    val chapterId: Int,
    val topicNumber: Int = 1,
    val questionNumber: Int = 1,
    val questionText: LocalizedText,
    val options: List<LocalizedText>, // Exactly 4 options
    val correctOptionIndex: Int,      // 0 to 3
    val explanation: LocalizedText = LocalizedText(
        en = "Option ${correctOptionIndex + 1} is the correct answer.",
        hi = "विकल्प ${correctOptionIndex + 1} सही उत्तर है।",
        gu = "વિકલ્પ ${correctOptionIndex + 1} સાચો જવાબ છે."
    )
) {
    constructor(
        id: String,
        chapterId: Int,
        question: LocalizedText,
        options: LocalizedList,
        correctOptionIndex: Int,
        topicNumber: Int = 1,
        questionNumber: Int = 1,
        explanation: LocalizedText = LocalizedText(
            en = "Option ${correctOptionIndex + 1} is the correct answer.",
            hi = "विकल्प ${correctOptionIndex + 1} सही उत्तर है।",
            gu = "વિકલ્પ ${correctOptionIndex + 1} સાચો જવાબ છે."
        )
    ) : this(
        id = id,
        chapterId = chapterId,
        topicNumber = topicNumber,
        questionNumber = questionNumber,
        questionText = question,
        options = (0..3).map { i ->
            LocalizedText(
                en = options.en.getOrElse(i) { "" },
                hi = options.hi.getOrElse(i) { "" },
                gu = options.gu.getOrElse(i) { "" }
            )
        },
        correctOptionIndex = correctOptionIndex,
        explanation = explanation
    )
}

data class Chapter(
    val id: Int,
    val chapterNumber: Int,
    val title: LocalizedText,
    val description: LocalizedText,
    val topics: List<LessonTopic>,
    val questionBank: List<Question> = emptyList(),
    val questions: List<Question> = emptyList(),
    val iconName: String = "menu_book"
) {
    // Returns active quiz questions (or default 15 from question bank)
    fun getActiveQuestions(): List<Question> {
        return if (questions.isNotEmpty()) questions else questionBank.take(15)
    }
}

/**
 * Generates an evenly distributed, randomized list of target indices (0..3) for A, B, C, D
 * ensuring no predictable patterns while balancing frequencies equally.
 */
fun generateBalancedTargets(count: Int, random: kotlin.random.Random = kotlin.random.Random.Default): List<Int> {
    if (count <= 0) return emptyList()
    val list = mutableListOf<Int>()
    for (i in 0 until count) {
        list.add(i % 4)
    }
    list.shuffle(random)
    // Prevent 3 consecutive identical indices to avoid accidental clustering
    for (i in 2 until list.size) {
        if (list[i] == list[i - 1] && list[i] == list[i - 2]) {
            val swapWith = (i + 1 until list.size).firstOrNull { list[it] != list[i] }
            if (swapWith != null) {
                val temp = list[i]
                list[i] = list[swapWith]
                list[swapWith] = temp
            }
        }
    }
    return list
}

/**
 * Creates a copy of this Question with options rearranged so that the correct option is placed
 * at [targetIndex] while keeping the answer key 100% strictly aligned with the actual correct option.
 */
fun Question.withBalancedOptions(targetIndex: Int, random: kotlin.random.Random = kotlin.random.Random.Default): Question {
    if (this.options.size != 4 || targetIndex !in 0..3) return this
    val correctOpt = this.options.getOrElse(this.correctOptionIndex) { this.options.first() }
    val distractors = this.options.filterIndexed { index, _ -> index != this.correctOptionIndex }.shuffled(random)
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

    val isGenericExplanation = this.explanation.en.startsWith("Option ") && this.explanation.en.endsWith(" is the correct answer.")
    val newExplanation = if (isGenericExplanation) {
        LocalizedText(
            en = "Option ${targetIndex + 1} is the correct answer.",
            hi = "विकल्प ${targetIndex + 1} सही उत्तर है।",
            gu = "વિકલ્પ ${targetIndex + 1} સાચો જવાબ છે."
        )
    } else {
        this.explanation
    }

    return this.copy(
        options = newOptions,
        correctOptionIndex = targetIndex,
        explanation = newExplanation
    )
}

/**
 * Rearranges options across a list of Questions so correct answers are balanced fairly
 * across A (0), B (1), C (2), and D (3) without any fixed predictable pattern.
 */
fun List<Question>.withBalancedOptionDistribution(random: kotlin.random.Random = kotlin.random.Random.Default): List<Question> {
    if (isEmpty()) return this
    val targets = generateBalancedTargets(size, random)
    return this.mapIndexed { idx, q ->
        q.withBalancedOptions(targets[idx], random)
    }
}
