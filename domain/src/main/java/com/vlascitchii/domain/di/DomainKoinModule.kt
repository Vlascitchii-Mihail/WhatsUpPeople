package com.vlascitchii.domain.di

import com.vlascitchii.domain.usecase.DisconnectMessages
import com.vlascitchii.domain.usecase.GetInitialChatInfoUseCase
import com.vlascitchii.domain.usecase.RetrieveMessages
import com.vlascitchii.domain.usecase.SendMessage
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.plugin.module.dsl.single

val domainKoinModule: Module = module {
    single<RetrieveMessages>()
    single<SendMessage>()
    single<DisconnectMessages>()
    single<GetInitialChatInfoUseCase>()
 }
