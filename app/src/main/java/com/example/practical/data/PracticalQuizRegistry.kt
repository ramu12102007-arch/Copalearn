package com.example.practical.data

import com.example.practical.model.PracticalQuizQuestion

/**
 * Central registry mapping each Practical chapter (1..11) to its own strictly separated
 * question bank, attempt question count, and passing score.
 *
 * Strict isolation rule: Practical chapters never share questions across chapters and
 * never include Lesson questions.
 */
object PracticalQuizRegistry {

    fun getQuestionBank(chapterNumber: Int): List<PracticalQuizQuestion> = when (chapterNumber) {
        1 -> PracticalChapter1Quiz.questionBank
        2 -> PracticalChapter2Quiz.questionBank
        3 -> PracticalChapter3Quiz.questionBank
        4 -> PracticalChapter4Quiz.questionBank
        5 -> PracticalChapter5Quiz.questionBank
        6 -> PracticalChapter6Quiz.questionBank
        7 -> PracticalChapter7Quiz.questionBank
        8 -> PracticalChapter8Quiz.questionBank
        9 -> PracticalChapter9Quiz.questionBank
        10 -> PracticalChapter10Quiz.questionBank
        11 -> PracticalChapter11Quiz.questionBank
        else -> emptyList()
    }

    fun getQuizQuestionCount(chapterNumber: Int): Int = when (chapterNumber) {
        1 -> PracticalChapter1Quiz.QUIZ_QUESTION_COUNT
        2 -> PracticalChapter2Quiz.QUIZ_QUESTION_COUNT
        3 -> PracticalChapter3Quiz.QUIZ_QUESTION_COUNT
        4 -> PracticalChapter4Quiz.QUIZ_QUESTION_COUNT
        5 -> PracticalChapter5Quiz.QUIZ_QUESTION_COUNT
        6 -> PracticalChapter6Quiz.QUIZ_QUESTION_COUNT
        7 -> PracticalChapter7Quiz.QUIZ_QUESTION_COUNT
        8 -> PracticalChapter8Quiz.QUIZ_QUESTION_COUNT
        9 -> PracticalChapter9Quiz.QUIZ_QUESTION_COUNT
        10 -> PracticalChapter10Quiz.QUIZ_QUESTION_COUNT
        11 -> PracticalChapter11Quiz.QUIZ_QUESTION_COUNT
        else -> 12
    }

    fun getPassingScore(chapterNumber: Int): Int = when (chapterNumber) {
        1 -> PracticalChapter1Quiz.PASSING_SCORE
        2 -> PracticalChapter2Quiz.PASSING_SCORE
        3 -> PracticalChapter3Quiz.PASSING_SCORE
        4 -> PracticalChapter4Quiz.PASSING_SCORE
        5 -> PracticalChapter5Quiz.PASSING_SCORE
        6 -> PracticalChapter6Quiz.PASSING_SCORE
        7 -> PracticalChapter7Quiz.PASSING_SCORE
        8 -> PracticalChapter8Quiz.PASSING_SCORE
        9 -> PracticalChapter9Quiz.PASSING_SCORE
        10 -> PracticalChapter10Quiz.PASSING_SCORE
        11 -> PracticalChapter11Quiz.PASSING_SCORE
        else -> 10
    }
}
