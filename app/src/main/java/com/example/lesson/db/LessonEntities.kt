package com.example.lesson.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "topic_progress", primaryKeys = ["chapterId", "topicId"])
data class TopicProgressEntity(
    val chapterId: Int,
    val topicId: String,
    val completed: Boolean = true,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "test_attempts")
data class TestAttemptEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val chapterId: Int,
    val score: Int,
    val totalQuestions: Int = 15,
    val percentage: Float,
    val passed: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "app_settings")
data class AppSettingEntity(
    @PrimaryKey
    val key: String,
    val value: String
)

@Entity(tableName = "unlocked_chapters")
data class UnlockedChapterEntity(
    @PrimaryKey
    val chapterId: Int,
    val unlockedAt: Long = System.currentTimeMillis()
)
