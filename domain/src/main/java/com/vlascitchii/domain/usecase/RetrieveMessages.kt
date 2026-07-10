package com.vlascitchii.domain.usecase

import com.vlascitchii.domain.model.DomainMessage
import com.vlascitchii.domain.repository.MessageRepository
import kotlinx.coroutines.flow.Flow

class RetrieveMessages(
    private val repository: MessageRepository
) : UseCase() {

    suspend operator fun invoke(): Flow<DomainMessage> {
        return repository.getMessages()
    }
}