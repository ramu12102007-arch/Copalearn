package com.example.practical.data

import com.example.lesson.db.AppSettingEntity
import com.example.lesson.db.LessonDao
import com.example.ui.screens.PracticalChapterItem
import com.example.ui.screens.getPracticalChapters
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

data class PracticalChapterProgress(
    val chapter: PracticalChapterItem,
    val completedTopicsCount: Int,
    val totalTopicsCount: Int,
    val isCompleted: Boolean,
    val percentage: Int
)

data class PracticalProgressSummary(
    val totalChapters: Int,
    val completedChapters: Int,
    val incompleteChapters: Int,
    val completionPercentage: Int,
    val chapterStatuses: List<PracticalChapterProgress>
)

/**
 * Manages persistent, reactive Practical chapter completion progress using Room `app_settings`
 * (strictly separated from Lesson `topic_progress` and Full COPA Mock Test Quiz History).
 *
 * Also honors any pre-existing passed Practical chapter rows (`chapterId` 101..111) in
 * `test_attempts` as completion state without exposing them as quiz history.
 */
class PracticalProgressRepository(
    private val dao: LessonDao
) {
    companion object {
        const val KEY_PRACTICAL_COMPLETED_TOPICS = "practical_completed_topics"
        const val KEY_PRACTICAL_COMPLETED_CHAPTERS = "practical_completed_chapters"
        private const val PRACTICAL_CHAPTER_ID_OFFSET = 100
    }

    suspend fun markPracticalTopicCompleted(chapterNumber: Int, topicId: Int) {
        if (chapterNumber !in 1..11 || topicId <= 0) return
        val existing = parseCompletedTopics(dao.getSettingDirect(KEY_PRACTICAL_COMPLETED_TOPICS)).toMutableSet()
        val key = chapterNumber to topicId
        if (existing.add(key)) {
            dao.saveSetting(
                AppSettingEntity(
                    key = KEY_PRACTICAL_COMPLETED_TOPICS,
                    value = serializeCompletedTopics(existing)
                )
            )
        }
    }

    suspend fun markPracticalChapterCompleted(chapterNumber: Int) {
        if (chapterNumber !in 1..11) return
        val existing = parseCompletedChapters(dao.getSettingDirect(KEY_PRACTICAL_COMPLETED_CHAPTERS)).toMutableSet()
        if (existing.add(chapterNumber)) {
            dao.saveSetting(
                AppSettingEntity(
                    key = KEY_PRACTICAL_COMPLETED_CHAPTERS,
                    value = existing.sorted().joinToString(",")
                )
            )
        }
    }

    fun observePracticalProgress(
        chapters: List<PracticalChapterItem> = getPracticalChapters()
    ): Flow<PracticalProgressSummary> {
        return combine(
            dao.getSetting(KEY_PRACTICAL_COMPLETED_TOPICS),
            dao.getSetting(KEY_PRACTICAL_COMPLETED_CHAPTERS),
            dao.getAllTestAttempts()
        ) { topicsSetting, chaptersSetting, legacyAttempts ->
            val completedTopicPairs = parseCompletedTopics(topicsSetting?.value)
            val completedChapterSet = parseCompletedChapters(chaptersSetting?.value)
            val legacyPassedChapters = legacyAttempts
                .filter { it.chapterId > PRACTICAL_CHAPTER_ID_OFFSET && it.passed }
                .map { it.chapterId - PRACTICAL_CHAPTER_ID_OFFSET }
                .toSet()

            val chapterStatuses = chapters.map { chapter ->
                val totalTopics = chapter.topicCount.coerceAtLeast(1)
                val completedTopicsInChapter = completedTopicPairs
                    .count { (chNum, tId) -> chNum == chapter.chapterNumber && tId in 1..totalTopics }
                    .coerceAtMost(totalTopics)

                val allTopicsDone = completedTopicsInChapter >= totalTopics
                val markedCompleted = chapter.chapterNumber in completedChapterSet ||
                    chapter.chapterNumber in legacyPassedChapters
                val isCompleted = markedCompleted || allTopicsDone

                val chapterPercentage = if (isCompleted) {
                    100
                } else {
                    ((completedTopicsInChapter.toFloat() / totalTopics.toFloat()) * 100f)
                        .toInt()
                        .coerceIn(0, 99)
                }

                PracticalChapterProgress(
                    chapter = chapter,
                    completedTopicsCount = if (isCompleted) totalTopics else completedTopicsInChapter,
                    totalTopicsCount = totalTopics,
                    isCompleted = isCompleted,
                    percentage = chapterPercentage
                )
            }

            val totalChapters = chapterStatuses.size
            val completedCount = chapterStatuses.count { it.isCompleted }
            val incompleteCount = (totalChapters - completedCount).coerceAtLeast(0)
            val overallPercent = if (totalChapters > 0) {
                ((completedCount.toFloat() / totalChapters.toFloat()) * 100f).toInt()
            } else {
                0
            }

            PracticalProgressSummary(
                totalChapters = totalChapters,
                completedChapters = completedCount,
                incompleteChapters = incompleteCount,
                completionPercentage = overallPercent,
                chapterStatuses = chapterStatuses
            )
        }
    }

    private fun parseCompletedTopics(raw: String?): Set<Pair<Int, Int>> {
        if (raw.isNullOrBlank()) return emptySet()
        return raw.split(",")
            .mapNotNull { token ->
                val parts = token.trim().split(":")
                if (parts.size == 2) {
                    val ch = parts[0].toIntOrNull()
                    val topic = parts[1].toIntOrNull()
                    if (ch != null && topic != null && ch in 1..11 && topic > 0) {
                        ch to topic
                    } else null
                } else null
            }
            .toSet()
    }

    private fun serializeCompletedTopics(items: Set<Pair<Int, Int>>): String {
        return items
            .sortedWith(compareBy<Pair<Int, Int>> { it.first }.thenBy { it.second })
            .joinToString(",") { (ch, topic) -> "$ch:$topic" }
    }

    private fun parseCompletedChapters(raw: String?): Set<Int> {
        if (raw.isNullOrBlank()) return emptySet()
        return raw.split(",")
            .mapNotNull { it.trim().toIntOrNull() }
            .filter { it in 1..11 }
            .toSet()
    }
}
