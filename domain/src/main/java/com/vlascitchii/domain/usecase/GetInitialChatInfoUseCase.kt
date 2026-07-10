package com.vlascitchii.domain.usecase

import com.vlascitchii.domain.model.ChatSessionDomain
import com.vlascitchii.domain.repository.ChatRepository

class GetInitialChatInfoUseCase(
    private val repository: ChatRepository
) : UseCase() {

    suspend operator fun invoke(id: String): ChatSessionDomain {
        return repository.getInitialChatSession(id)
    }
}