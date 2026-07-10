package com.vlascitchii.domain.model

data class ChatSessionDomain(
    val id: String,
    val senderName: String,
    val senderAvatar: String,
    val lastMessages: List<DomainMessage>
)
