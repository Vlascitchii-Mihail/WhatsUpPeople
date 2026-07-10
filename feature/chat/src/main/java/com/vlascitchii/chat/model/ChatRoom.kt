package com.vlascitchii.chat.model

import com.vlascitchii.domain.model.ChatSessionDomain

data class ChatRoom(
    val id: String = "",
    val name: String = "",
    val avatar: String = "",
    val lastMessages: List<ChatMessage> = emptyList()
)

fun ChatSessionDomain.toChatRoom(): ChatRoom {
    return ChatRoom(
        id = id,
        name = senderName,
        avatar = senderAvatar,
        lastMessages = lastMessages.map { chatSessionDomain ->
            chatSessionDomain.toChatMessage()
        }
    )
}
