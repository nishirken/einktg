package com.example.einktg.data.repository

import android.util.Log
import com.example.einktg.data.api.TelegramApi
import com.example.einktg.data.models.TelegramChatDto
import com.example.einktg.data.models.toDomainModel
import com.example.einktg.domain.models.Chat
import com.example.einktg.domain.repository.TelegramRepository
import com.example.einktg.presentation.models.AuthState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject

class TelegramRepositoryImpl(
    private val telegramApi: TelegramApi
) : TelegramRepository {
    
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    
    private val _authState = MutableStateFlow<AuthState>(AuthState.Initializing)
    override val authState: Flow<AuthState> = _authState.asStateFlow()
    
    private val _chats = MutableStateFlow<List<Chat>>(emptyList())
    override val chats: Flow<List<Chat>> = _chats.asStateFlow()
    
    init {
        startListeningToUpdates()
    }

    private fun startListeningToUpdates() {
        scope.launch {
            telegramApi.receiveUpdates().collect { update ->
                handleUpdate(update)
            }
        }
    }
    
    private fun handleUpdate(rawUpdate: String) {
        try {
            val json = JSONObject(rawUpdate)
            val type = json.getString("@type")
            
            when (type) {
                "updateAuthorizationState" -> {
                    handleAuthorizationUpdate(json)
                }
                "updateNewChat" -> {
                    handleNewChatUpdate(json)
                }
                "chats" -> {
                    handleChatsResponse(json)
                }
            }
        } catch (e: Exception) {
            _authState.value = AuthState.Error("Failed to parse update: ${e.message}")
        }
    }
    
    private fun handleAuthorizationUpdate(json: JSONObject) {
        val authStateJson = json.getJSONObject("authorization_state")
        val authType = authStateJson.getString("@type")
        
        _authState.value = when (authType) {
            "authorizationStateWaitTdlibParameters" -> AuthState.Initializing
            "authorizationStateWaitPhoneNumber" -> AuthState.WaitingForPhoneNumber
            "authorizationStateWaitCode" -> AuthState.WaitingForCode
            "authorizationStateWaitPassword" -> AuthState.WaitingForPassword
            "authorizationStateReady" -> AuthState.Ready
            else -> AuthState.Error("Unknown auth state: $authType")
        }
    }
    
    private fun handleNewChatUpdate(json: JSONObject) {
        // Handle individual chat updates
        try {
            val chatJson = json.getJSONObject("chat")
            val chatDto = parseChatFromJson(chatJson)
            val chat = chatDto.toDomainModel()
            
            val currentChats = _chats.value.toMutableList()
            val existingIndex = currentChats.indexOfFirst { it.id == chat.id }
            
            if (existingIndex >= 0) {
                currentChats[existingIndex] = chat
            } else {
                currentChats.add(chat)
            }
            
            _chats.value = currentChats
        } catch (e: Exception) {
            // Handle parsing error
        }
    }
    
    private fun handleChatsResponse(json: JSONObject) {
        try {
            val chatIds = json.getJSONArray("chat_ids")
            // Note: This is a simplified implementation
            // In real TDLib, you'd need to get chat details for each ID
        } catch (e: Exception) {
            // Handle parsing error
        }
    }
    
    private fun parseChatFromJson(json: JSONObject): TelegramChatDto {
        return TelegramChatDto(
            id = json.getLong("id"),
            title = json.getString("title"),
            unread_count = json.optInt("unread_count", 0),
            type = json.getJSONObject("type").getString("@type")
        )
    }
    
    override suspend fun startAuthorization(apiId: String, apiHash: String) {
        telegramApi.setTdlibParameters(apiId, apiHash)
    }

    override suspend fun setPhoneNumber(phoneNumber: String) {
        telegramApi.setAuthenticationPhoneNumber(phoneNumber)
    }

    override suspend fun setVerificationCode(code: String) {
        telegramApi.checkAuthenticationCode(code)
    }

    override suspend fun setPassword(password: String) {
        telegramApi.checkAuthenticationPassword(password)
    }

    override suspend fun loadChats() {
        telegramApi.getChats()
    }
    
    override fun close() {
        telegramApi.close()
    }
}