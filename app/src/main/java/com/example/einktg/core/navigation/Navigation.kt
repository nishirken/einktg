package com.example.einktg.core.navigation

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.einktg.presentation.screens.auth.AuthScreen
import com.example.einktg.presentation.screens.chat.ChatListScreen
import com.example.einktg.core.di.Dependencies

sealed class Screen {
    object Auth : Screen()
    object ChatList : Screen()
}

@Composable
fun AppNavigation(
    dependencies: Dependencies,
    modifier: Modifier = Modifier
) {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Auth) }
    
    when (currentScreen) {
        Screen.Auth -> {
            AuthScreen(
                viewModel = dependencies.authViewModel,
                onAuthenticationSuccess = {
                    currentScreen = Screen.ChatList
                },
                modifier = modifier
            )
        }
        
        Screen.ChatList -> {
            ChatListScreen(
                viewModel = dependencies.chatListViewModel,
                modifier = modifier
            )
        }
    }
}