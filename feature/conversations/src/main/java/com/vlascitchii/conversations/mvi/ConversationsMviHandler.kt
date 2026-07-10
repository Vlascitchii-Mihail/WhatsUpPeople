package com.vlascitchii.conversations.mvi

import com.vlascitchii.conversations.ConversationsViewModel
import com.vlascitchii.framework.mvi.MviHandler

class ConversationsMviHandler(
    private val conversationsViewModel: ConversationsViewModel,
    private val navigationHandler: (ConversationsScreenEvent) -> Unit
) : MviHandler<ConversationsAction, ConversationsScreenEvent> {

    override fun submitAction(action: ConversationsAction) {
        conversationsViewModel.submitAction(action)
    }

    override fun submitSingleNavigationEvent(event: ConversationsScreenEvent) {
        navigationHandler.invoke(event)
    }
}