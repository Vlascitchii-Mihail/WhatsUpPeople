package com.vlascitchii.domain.usecase

import com.vlascitchii.domain.model.DomainMessage
import com.vlascitchii.domain.repository.MessageRepository

class SendMessage(
    private val repository: MessageRepository
) : UseCase() {

    suspend operator fun invoke(domainMessage: DomainMessage) {
        repository.sendMessage(domainMessage)
    }
}