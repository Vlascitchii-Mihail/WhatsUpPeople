package com.vlascitchii.domain.repository

import com.vlascitchii.domain.model.DomainMessage
import kotlinx.coroutines.flow.Flow

interface MessageRepository {

    suspend fun getMessages(): Flow<DomainMessage>
    suspend fun sendMessage(domainMessage: DomainMessage)
    suspend fun disconnect()
}