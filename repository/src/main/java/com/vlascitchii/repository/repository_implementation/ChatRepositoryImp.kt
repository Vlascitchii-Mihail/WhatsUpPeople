package com.vlascitchii.repository.repository_implementation

import com.vlascitchii.domain.model.ChatSessionDomain
import com.vlascitchii.domain.repository.ChatRepository
import com.vlascitchii.repository.datasource.remote.ChatSessionDataSource

class ChatRepositoryImp(
    private val chatSession: ChatSessionDataSource
) : ChatRepository {

    override suspend fun getInitialChatSession(id: String): ChatSessionDomain {
        return chatSession.getInitialChatSession(id)
    }
}