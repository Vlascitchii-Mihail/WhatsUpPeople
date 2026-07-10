package com.vlascitchii.conversations.di

import com.vlascitchii.conversations.ConversationsViewModel
import org.koin.core.module.Module
import org.koin.dsl.module

val conversationsKoinModule: Module = module {
    single<ConversationsViewModel> {
        ConversationsViewModel()
    }
}