package com.vlascitchii.repository.repository_implementation

import com.vlascitchii.domain.model.DomainMessage
import com.vlascitchii.domain.repository.MessageRepository
import com.vlascitchii.repository.datasource.remote.MessageWebsocketDataSource
import kotlinx.coroutines.flow.Flow

class MessageRepositoryImpl(
    private val dataSource: MessageWebsocketDataSource
) : MessageRepository {
    override suspend fun getMessages(): Flow<DomainMessage> {
        return dataSource.connect()
    }

    override suspend fun sendMessage(domainMessage: DomainMessage) {
        dataSource.sendMessage(domainMessage)
    }

    override suspend fun disconnect() {
        dataSource.disconnect()
    }
}
