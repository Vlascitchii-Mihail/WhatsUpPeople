package com.vlascitchii.domain.model

data class DomainMessage(
    val id: String = "",
    val senderName: String = "",
    val senderAvatar: String = "",
    val timestamp: String = "",
    val isMine: Boolean = false,
    val contentType: ContentType = ContentType.TEXT,
    val content: String = "",
    val contentDescription: String = ""
) {
    enum class ContentType {
        TEXT, IMAGE
    }
}
