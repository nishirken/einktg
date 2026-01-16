package com.example.einktg.domain.repository

import com.example.einktg.domain.models.Chat
import com.example.einktg.presentation.models.AuthState
import kotlinx.coroutines.flow.Flow

interface TelegramRepository {
    val authState: Flow<AuthState>
    val chats: Flow<List<Chat>>
    
    suspend fun startAuthorization(apiId: String, apiHash: String)
    suspend fun setPhoneNumber(phoneNumber: String)
    suspend fun setVerificationCode(code: String)
    suspend fun setPassword(password: String)
    suspend fun loadChats()
    fun close()
}