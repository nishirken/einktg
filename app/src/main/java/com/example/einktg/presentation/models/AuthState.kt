package com.example.einktg.presentation.models

sealed class AuthState {
    object Initializing : AuthState()
    object WaitingForPhoneNumber : AuthState()
    object WaitingForCode : AuthState()
    object WaitingForPassword : AuthState()
    object Ready : AuthState()
    data class Error(val message: String) : AuthState()
}