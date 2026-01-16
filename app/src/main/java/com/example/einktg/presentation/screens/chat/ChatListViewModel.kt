package com.example.einktg.presentation.screens.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.einktg.domain.models.Chat
import com.example.einktg.domain.repository.TelegramRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ChatListViewModel(
    private val repository: TelegramRepository
) : ViewModel() {

    val chats: StateFlow<List<Chat>> = repository.chats
        .stateIn(
            scope = viewModelScope,
            started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun loadChats() {
        viewModelScope.launch {
            try {
                repository.loadChats()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}