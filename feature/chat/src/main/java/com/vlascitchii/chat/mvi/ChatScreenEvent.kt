package com.vlascitchii.chat.mvi

import com.vlascitchii.framework.mvi.UiSingleEvent

sealed class ChatScreenEvent : UiSingleEvent {
    data object PopBackScreenEvent : ChatScreenEvent()
}