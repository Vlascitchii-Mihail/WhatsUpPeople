package com.vlascitchii.domain.usecase

import com.vlascitchii.domain.repository.MessageRepository

class DisconnectMessages(
    private val repository: MessageRepository
) : UseCase() {

    suspend operator fun invoke() {
        repository.disconnect()
    }
}
