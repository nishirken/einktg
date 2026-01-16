package com.example.einktg.domain.models

import java.time.Instant

data class Message(
    val id: Long,
    val chatId: Long,
    val senderId: Long,
    val content: String,
    val timestamp: Instant,
    val isOutgoing: Boolean = false
)