package com.flashit.app.data

import androidx.lifecycle.LiveData

class MessageRepository(private val messageDao: MessageDao) {
    val allMessages: LiveData<List<Message>> = messageDao.getAllMessages()

    suspend fun insert(message: Message): Long {
        return messageDao.insert(message)
    }

    suspend fun update(message: Message) {
        messageDao.update(message)
    }

    suspend fun delete(message: Message) {
        messageDao.delete(message)
    }

    suspend fun getRandomMessage(): Message? {
        return messageDao.getLeastDisplayedMessage()
    }

    suspend fun incrementDisplayCount(id: Long) {
        messageDao.incrementDisplayCount(id)
    }

    suspend fun getMessageCount(): Int {
        return messageDao.getMessageCount()
    }

    suspend fun getActiveMessageCount(): Int {
        return messageDao.getActiveMessageCount()
    }
}
