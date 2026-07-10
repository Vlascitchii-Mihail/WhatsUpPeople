package com.vlascitchii.websocket.model

import com.vlascitchii.domain.model.DomainMessage
import com.vlascitchii.websocket.model.WebsocketMessageModel.Companion.TYPE_IMAGE
import com.vlascitchii.websocket.model.WebsocketMessageModel.Companion.TYPE_TEXT
import kotlinx.serialization.Serializable

@Serializable
data class WebsocketMessageModel(
    val id: String,
    val message: String,
    val senderName: String,
    val senderAvatar: String,
    val timestamp: String,
    val isMine: Boolean,
    val messageType: String,
    val messageDescription: String
) {
    companion object {
        const val TYPE_TEXT = "TEXT"
        const val TYPE_IMAGE = "IMAGE"

        fun fromDomain(domainMessage: DomainMessage): WebsocketMessageModel {
            return WebsocketMessageModel(
                id = domainMessage.id,
                message = domainMessage.content,
                senderAvatar = domainMessage.senderAvatar,
                senderName = domainMessage.senderName,
                timestamp = domainMessage.timestamp,
                isMine = domainMessage.isMine,
                messageType = domainMessage.fromContentType(),
                messageDescription = domainMessage.contentDescription
            )
        }
    }

    fun toDomain(): DomainMessage {
        return DomainMessage(
            id = id,
            content = message,
            senderAvatar = senderAvatar,
            senderName = senderName,
            timestamp = timestamp,
            isMine = isMine,
            contentDescription = messageDescription,
            contentType = toContentType()
        )
    }

    fun toContentType(): DomainMessage.ContentType {
        return when (messageType) {
            TYPE_IMAGE -> DomainMessage.ContentType.IMAGE
            else -> DomainMessage.ContentType.TEXT
        }
    }

}

fun DomainMessage.fromContentType(): String {
    return when (contentType) {
        DomainMessage.ContentType.IMAGE -> TYPE_IMAGE
        else -> TYPE_TEXT
    }
}
