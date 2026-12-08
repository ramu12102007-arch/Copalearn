package com.example.lesson.data

import com.example.lesson.model.Chapter

object LessonRepository {
    private val chapters: List<Chapter> by lazy {
        listOf(
            Chapter1Data.getChapter(),
            Chapter2Data.getChapter(),
            Chapter3Data.getChapter(),
            Chapter4Data.getChapter(),
            Chapter5Data.getChapter()
        ) + UpcomingChaptersData.getUpcomingChapters()
    }

    fun getAllChapters(): List<Chapter> = chapters

    fun getChapterById(id: Int): Chapter? = chapters.find { it.id == id }

    fun getTopic(chapterId: Int, topicId: String) =
        getChapterById(chapterId)?.topics?.find { it.id == topicId }
}
