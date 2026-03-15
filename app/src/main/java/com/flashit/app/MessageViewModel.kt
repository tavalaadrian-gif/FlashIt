package com.flashit.app

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.flashit.app.data.Message
import com.flashit.app.data.MessageRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MessageViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: MessageRepository
    val allMessages: LiveData<List<Message>>

    init {
        val app = application as FlashItApplication
        repository = app.repository
        allMessages = repository.allMessages
    }

    fun insert(message: Message) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(message)
    }

    fun update(message: Message) = viewModelScope.launch(Dispatchers.IO) {
        repository.update(message)
    }

    fun delete(message: Message) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(message)
    }

    fun toggleActive(message: Message) = viewModelScope.launch(Dispatchers.IO) {
        repository.update(message.copy(isActive = !message.isActive))
    }
}
