package com.vlascitchii.repository.datasource.remote

import com.vlascitchii.domain.model.DomainMessage
import kotlinx.coroutines.flow.Flow

interface MessageWebsocketDataSource {

    suspend fun connect(): Flow<DomainMessage>
    suspend fun sendMessage(domainMessage: DomainMessage)
    suspend fun disconnect()
}