package com.vlascitchii.chat.di

import com.vlascitchii.chat.ChatViewModel
import com.vlascitchii.domain.usecase.RetrieveMessages
import com.vlascitchii.framework.di.DispatcherIO
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import org.koin.core.qualifier.named
import org.koin.dsl.module
import org.koin.plugin.module.dsl.single

val chatModule = module {
    single<ChatViewModel> {
        ChatViewModel(
            retrieveMessage = get(),
            sendMessage = get(),
            disconnectMessages = get(),
            getInitialChatInfoUseCase = get(),
            dispatcher = get<CoroutineDispatcher>(qualifier = named<DispatcherIO>())
        )
    }
}