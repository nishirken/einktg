package com.example.einktg.domain.models

data class Chat(
    val id: Long,
    val title: String,
    val photo: String? = null,
    val lastMessage: String? = null,
    val unreadCount: Int = 0,
    val type: ChatType = ChatType.PRIVATE
)

enum class ChatType {
    PRIVATE,
    GROUP,
    SUPERGROUP,
    CHANNEL
}