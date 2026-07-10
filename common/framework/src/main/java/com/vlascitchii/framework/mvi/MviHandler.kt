package com.vlascitchii.framework.mvi

interface MviHandler<ACTION: UiAction, EVENT: UiSingleEvent> {

    fun submitAction(action: ACTION)
    fun submitSingleNavigationEvent(event: EVENT)
}
