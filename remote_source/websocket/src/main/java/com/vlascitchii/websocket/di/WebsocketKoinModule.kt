package com.vlascitchii.websocket.di

import com.vlascitchii.repository.datasource.remote.ChatSessionDataSource
import com.vlascitchii.repository.datasource.remote.MessageWebsocketDataSource
import com.vlascitchii.websocket.RestClient
import com.vlascitchii.websocket.WebSocketClient
import com.vlascitchii.websocket.datasource.ChatSessionDataSourceImpl
import com.vlascitchii.websocket.datasource.MessageWebsocketDataSourceImpl
import io.ktor.client.HttpClient
import org.koin.core.qualifier.named
import org.koin.dsl.module

object WEBSOCKET_URL
object WEBSOCKET_CLIENT
object API_CHAT_ROOM_URL
object API_CLIENT

val websocketKoinModule = module {
    single<MessageWebsocketDataSource> {
        MessageWebsocketDataSourceImpl(
            httpClient = get<HttpClient>(named<WEBSOCKET_CLIENT>()),
            websocketUrl = get<String>(named<WEBSOCKET_URL>())
        )
    }
    single<ChatSessionDataSource> {
        ChatSessionDataSourceImpl(
            client = get<HttpClient>(named<API_CLIENT>()),
            url = get<String>(named<API_CHAT_ROOM_URL>())
        )
    }
    single(named<API_CLIENT>()) {
        RestClient.client
    }
    single(named<WEBSOCKET_CLIENT>()) {
        WebSocketClient.client
    }
    single(named<WEBSOCKET_URL>()) {
        "ws://whatspackt.com/chat/%s"
    }
    single(named<API_CHAT_ROOM_URL>()) {
        "http://whatspackt.com/chats/%s"
    }
}
