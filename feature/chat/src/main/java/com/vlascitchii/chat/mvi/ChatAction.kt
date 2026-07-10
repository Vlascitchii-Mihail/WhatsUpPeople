package com.vlascitchii.chat.mvi

import com.vlascitchii.framework.mvi.UiAction

sealed class ChatAction : UiAction {
    data object LoadAndUpdateMessagesAction: ChatAction()
    data class SendMessageAction(val messageText: String = ""): ChatAction()
    data class LoadChatInformationAction(val id: String = "") : ChatAction()
}