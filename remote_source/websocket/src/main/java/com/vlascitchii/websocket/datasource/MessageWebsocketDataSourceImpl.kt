package com.vlascitchii.websocket.datasource

import com.vlascitchii.domain.model.DomainMessage
import com.vlascitchii.repository.datasource.remote.MessageWebsocketDataSource
import com.vlascitchii.websocket.model.WebsocketMessageModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.websocket.DefaultClientWebSocketSession
import io.ktor.client.plugins.websocket.converter
import io.ktor.client.plugins.websocket.webSocketSession
import io.ktor.client.request.url
import io.ktor.serialization.deserialize
import io.ktor.serialization.serialize
import io.ktor.websocket.CloseReason
import io.ktor.websocket.Frame
import io.ktor.websocket.close
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow

class MessageWebsocketDataSourceImpl (
    private val httpClient: HttpClient,
    private val websocketUrl: String
) : MessageWebsocketDataSource {
    private lateinit var websocketSession: DefaultClientWebSocketSession

    override suspend fun connect(): Flow<DomainMessage> {
        return httpClient.webSocketSession { url(websocketUrl) }
            .apply { websocketSession = this }
            .incoming
            .receiveAsFlow()
            .map { frame ->
                websocketSession.handleMessage(frame)
            }
            .filterNotNull()
            .map { it.toDomain() }
    }

    private suspend fun DefaultClientWebSocketSession.handleMessage(frame: Frame)
        : WebsocketMessageModel? {
        return when(frame) {
            is Frame.Text -> converter?.deserialize(frame)
            is Frame.Close -> {
                disconnect()
                null
            }
            else -> null
        }
    }

    override suspend fun sendMessage(domainMessage: DomainMessage) {
        val webSocketMessage = WebsocketMessageModel.fromDomain(domainMessage)
        websocketSession.converter?.serialize(webSocketMessage)?.let {
            websocketSession.send(it)
        }
    }

    override suspend fun disconnect() {
        websocketSession.close(
            CloseReason(
                CloseReason.Codes.NORMAL,
                "Disconnect"
            )
        )
    }
}