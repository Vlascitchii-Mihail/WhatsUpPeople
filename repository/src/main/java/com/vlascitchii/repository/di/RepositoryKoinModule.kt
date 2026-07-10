package com.vlascitchii.repository.di

import com.vlascitchii.domain.repository.ChatRepository
import com.vlascitchii.domain.repository.MessageRepository
import com.vlascitchii.repository.repository_implementation.ChatRepositoryImp
import com.vlascitchii.repository.repository_implementation.MessageRepositoryImpl
import org.koin.core.module.Module
import org.koin.dsl.module

val repositoryKoinModule: Module = module {
    single<MessageRepository> { MessageRepositoryImpl(get()) }
    single<ChatRepository> { ChatRepositoryImp(get()) }
}
