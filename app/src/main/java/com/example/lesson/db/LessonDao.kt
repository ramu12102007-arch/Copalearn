package com.example.lesson.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LessonDao {
    @Query("SELECT * FROM topic_progress")
    fun getAllCompletedTopics(): Flow<List<TopicProgressEntity>>

    @Query("SELECT * FROM topic_progress WHERE chapterId = :chapterId")
    fun getCompletedTopicsForChapter(chapterId: Int): Flow<List<TopicProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markTopicCompleted(entity: TopicProgressEntity)

    @Query("DELETE FROM topic_progress WHERE chapterId = :chapterId AND topicId = :topicId")
    suspend fun unmarkTopicCompleted(chapterId: Int, topicId: String)

    @Query("SELECT * FROM test_attempts ORDER BY timestamp DESC")
    fun getAllTestAttempts(): Flow<List<TestAttemptEntity>>

    @Query("SELECT * FROM test_attempts WHERE chapterId = :chapterId ORDER BY timestamp DESC")
    fun getTestAttemptsForChapter(chapterId: Int): Flow<List<TestAttemptEntity>>

    @Query("SELECT * FROM test_attempts WHERE chapterId = :chapterId ORDER BY timestamp DESC LIMIT 1")
    fun getLatestTestAttemptForChapter(chapterId: Int): Flow<TestAttemptEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveTestAttempt(entity: TestAttemptEntity): Long

    @Query("SELECT * FROM app_settings WHERE `key` = :key LIMIT 1")
    fun getSetting(key: String): Flow<AppSettingEntity?>

    @Query("SELECT value FROM app_settings WHERE `key` = :key LIMIT 1")
    suspend fun getSettingDirect(key: String): String?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSetting(entity: AppSettingEntity)

    @Query("SELECT chapterId FROM unlocked_chapters")
    fun getUnlockedChapterIds(): Flow<List<Int>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun unlockChapter(entity: UnlockedChapterEntity)
}
