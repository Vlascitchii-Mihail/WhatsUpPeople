package com.vlascitchii.websocket.model

import com.vlascitchii.domain.model.ChatSessionDomain
import kotlinx.serialization.Serializable

@Serializable
data class ChatSessionModel(
    val id: String,
    val senderName: String,
    val senderAvatar: String,
    val lastMessages: List<WebsocketMessageModel>
) {

    fun toDomain(): ChatSessionDomain {
        return ChatSessionDomain(
            id = id,
            senderName = senderName,
            senderAvatar = senderAvatar,
            lastMessages = lastMessages.map { it.toDomain() }
        )
    }
}
