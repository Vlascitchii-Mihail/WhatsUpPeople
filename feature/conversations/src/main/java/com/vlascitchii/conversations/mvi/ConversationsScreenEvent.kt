package com.vlascitchii.conversations.mvi

import com.vlascitchii.framework.mvi.UiSingleEvent

sealed class ConversationsScreenEvent : UiSingleEvent {

    data object NavigationOnNewConversationEvent : ConversationsScreenEvent()
    data class NavigationOnChatEvent(val chatId: String) : ConversationsScreenEvent()
}