package com.vlascitchii.chat.model

class ChatUiState(
    val messages : List<ChatMessage> = emptyList(),
    val initialChatData: ChatRoom = ChatRoom()
)