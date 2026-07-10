package com.vlascitchii.websocket.datasource

import com.vlascitchii.domain.model.ChatSessionDomain
import com.vlascitchii.repository.datasource.remote.ChatSessionDataSource
import com.vlascitchii.websocket.model.ChatSessionModel
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ChatSessionDataSourceImpl(
    private val client: HttpClient,
    private val url: String
) : ChatSessionDataSource {

    override suspend fun getInitialChatSession(id: String): ChatSessionDomain {
        return client.get(url.format(id)).body<ChatSessionModel>().toDomain()
    }
}