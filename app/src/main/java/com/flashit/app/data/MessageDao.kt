package com.flashit.app.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface MessageDao {
    @Query("SELECT * FROM messages ORDER BY createdAt DESC")
    fun getAllMessages(): LiveData<List<Message>>

    @Query("SELECT * FROM messages WHERE isActive = 1 ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomActiveMessage(): Message?

    @Query("SELECT * FROM messages WHERE isActive = 1 ORDER BY displayCount ASC, RANDOM() LIMIT 1")
    suspend fun getLeastDisplayedMessage(): Message?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(message: Message): Long

    @Update
    suspend fun update(message: Message)

    @Delete
    suspend fun delete(message: Message)

    @Query("UPDATE messages SET displayCount = displayCount + 1, lastDisplayedAt = :timestamp WHERE id = :id")
    suspend fun incrementDisplayCount(id: Long, timestamp: Long = System.currentTimeMillis())

    @Query("SELECT COUNT(*) FROM messages")
    suspend fun getMessageCount(): Int

    @Query("SELECT COUNT(*) FROM messages WHERE isActive = 1")
    suspend fun getActiveMessageCount(): Int
}
