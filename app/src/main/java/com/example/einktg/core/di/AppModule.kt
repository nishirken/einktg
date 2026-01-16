package com.example.einktg.core.di

import com.example.einktg.data.api.TelegramApi
import com.example.einktg.data.api.TelegramApiImpl
import com.example.einktg.data.repository.TelegramRepositoryImpl
import com.example.einktg.domain.repository.TelegramRepository
import com.example.einktg.presentation.screens.auth.AuthViewModel
import com.example.einktg.presentation.screens.chat.ChatListViewModel
import io.github.up9cloud.td.JsonClient

object AppModule {

    // Data Layer
    fun provideJsonClient(): JsonClient = JsonClient()

    fun provideTelegramApi(jsonClient: JsonClient): TelegramApi =
        TelegramApiImpl(jsonClient)

    fun provideTelegramRepository(telegramApi: TelegramApi): TelegramRepository =
        TelegramRepositoryImpl(telegramApi)

    // Presentation Layer
    fun provideAuthViewModel(repository: TelegramRepository): AuthViewModel =
        AuthViewModel(repository)

    fun provideChatListViewModel(repository: TelegramRepository): ChatListViewModel =
        ChatListViewModel(repository)

    // Convenience method to get all dependencies
    fun provideDependencies(): Dependencies {
        val jsonClient = provideJsonClient()
        val telegramApi = provideTelegramApi(jsonClient)
        val repository = provideTelegramRepository(telegramApi)

        return Dependencies(
            authViewModel = provideAuthViewModel(repository),
            chatListViewModel = provideChatListViewModel(repository),
            repository = repository
        )
    }
}

data class Dependencies(
    val authViewModel: AuthViewModel,
    val chatListViewModel: ChatListViewModel,
    val repository: TelegramRepository
)