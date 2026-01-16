package com.example.einktg.data.models

import com.example.einktg.domain.models.Chat
import com.example.einktg.domain.models.ChatType

data class TelegramChatDto(
    val id: Long,
    val title: String,
    val photo: TelegramPhotoDto? = null,
    val last_message: TelegramMessageDto? = null,
    val unread_count: Int = 0,
    val type: String = "chatTypePrivate"
)

data class TelegramPhotoDto(
    val small: String? = null,
    val big: String? = null
)

data class TelegramMessageDto(
    val id: Long,
    val content: TelegramMessageContentDto,
    val date: Long
)

data class TelegramMessageContentDto(
    val text: TelegramFormattedTextDto? = null
)

data class TelegramFormattedTextDto(
    val text: String
)

fun TelegramChatDto.toDomainModel(): Chat {
    return Chat(
        id = id,
        title = title,
        photo = photo?.small,
        lastMessage = last_message?.content?.text?.text,
        unreadCount = unread_count,
        type = when (type) {
            "chatTypePrivate" -> ChatType.PRIVATE
            "chatTypeBasicGroup" -> ChatType.GROUP
            "chatTypeSupergroup" -> ChatType.SUPERGROUP
            "chatTypeChannel" -> ChatType.CHANNEL
            else -> ChatType.PRIVATE
        }
    )
}