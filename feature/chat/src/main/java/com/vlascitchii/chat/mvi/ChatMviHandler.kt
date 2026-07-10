package com.vlascitchii.chat.mvi

import com.vlascitchii.chat.ChatViewModel
import com.vlascitchii.framework.mvi.MviHandler

class ChatMviHandler(
    private val chatViewModel: ChatViewModel,
    private val navigationHandler: (ChatScreenEvent) -> Unit
) : MviHandler<ChatAction, ChatScreenEvent> {

    override fun submitAction(action: ChatAction) {
        chatViewModel.submitAction(action)
    }

    override fun submitSingleNavigationEvent(event: ChatScreenEvent) {
        navigationHandler.invoke(event)
    }
}
