package com.flashit.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
data class Message(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val text: String,
    val isActive: Boolean = true,
    val displayCount: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val lastDisplayedAt: Long? = null
)
