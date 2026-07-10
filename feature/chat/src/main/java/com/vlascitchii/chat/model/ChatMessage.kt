package com.vlascitchii.chat.model

import com.vlascitchii.domain.model.DomainMessage

data class ChatMessage(
    val id: String,
    val senderName: String,
    val senderAvatar: String,
    val timestamp: String,
    val isMine: Boolean,
    val messageContent: MessageContent,
    val content: String,
    val contentDescription: String
)

sealed class MessageContent {
    data class TextMessage(val message: String) : MessageContent()
    data class ImageMessage(
        val imageUri: String,
        val contentDescription: String
    ) : MessageContent()
}

fun DomainMessage.toChatMessage(): ChatMessage {
    return ChatMessage(
        id = id,
        senderName = senderName,
        senderAvatar = senderAvatar,
        timestamp = timestamp,
        isMine = isMine,
        messageContent = getMessageContent(),
        content = content,
        contentDescription = contentDescription
    )
}

fun DomainMessage.getMessageContent() : MessageContent {
    return when(contentType) {
        DomainMessage.ContentType.TEXT -> MessageContent.TextMessage(content)
        DomainMessage.ContentType.IMAGE -> MessageContent.ImageMessage(
            content,
            contentDescription
        )
    }
}
