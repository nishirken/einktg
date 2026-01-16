package com.example.einktg.presentation.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.einktg.core.utils.Config
import com.example.einktg.domain.repository.TelegramRepository
import com.example.einktg.presentation.models.AuthState
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AuthViewModel(
    private val repository: TelegramRepository
) : ViewModel() {

    val authState: StateFlow<AuthState> = repository.authState
        .stateIn(
            scope = viewModelScope,
            started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
            initialValue = AuthState.Initializing
        )

    fun startAuthentication() {
        viewModelScope.launch {
            try {
                repository.startAuthorization(
                    apiId = Config.apiId,
                    apiHash = Config.apiHash
                )
            } catch (e: Exception) {
                // Handle error - could log or update UI state
            }
        }
    }

    fun submitPhoneNumber(phoneNumber: String) {
        viewModelScope.launch {
            try {
                repository.setPhoneNumber(phoneNumber)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun submitVerificationCode(code: String) {
        viewModelScope.launch {
            try {
                repository.setVerificationCode(code)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun submitPassword(password: String) {
        viewModelScope.launch {
            try {
                repository.setPassword(password)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}