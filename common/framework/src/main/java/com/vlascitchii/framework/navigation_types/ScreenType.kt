package com.vlascitchii.framework.navigation_types

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

const val CONVERSATIONS_LIST = "ConversationsList"

const val NEW_CONVERSATION = "CreateConversation"

const val CHAT = "Chat"


@Serializable
sealed class ScreenType(val name: String) : NavKey {

    @Serializable
    data object ConversationList: ScreenType(CONVERSATIONS_LIST)
    @Serializable
    data object CreateConversation: ScreenType(NEW_CONVERSATION)
    @Serializable
    data class Chat(val chatId: String): ScreenType(CHAT)
}
