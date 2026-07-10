package com.vlascitchii.repository.datasource.remote

import com.vlascitchii.domain.model.ChatSessionDomain

interface ChatSessionDataSource {

    suspend fun getInitialChatSession(id: String): ChatSessionDomain
}