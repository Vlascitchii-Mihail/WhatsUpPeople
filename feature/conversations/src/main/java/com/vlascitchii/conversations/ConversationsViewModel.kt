package com.vlascitchii.conversations

import com.vlascitchii.conversations.mvi.ConversationsAction
import com.vlascitchii.framework.mvi.CommonMVIViewModel

class ConversationsViewModel(

) : CommonMVIViewModel<ConversationsAction>(){

    override fun handleAction(action: ConversationsAction) {}
}