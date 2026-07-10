package com.vlascitchii.domain.repository

import com.vlascitchii.domain.model.ChatSessionDomain

interface ChatRepository {

    suspend fun getInitialChatSession(id: String): ChatSessionDomain
}