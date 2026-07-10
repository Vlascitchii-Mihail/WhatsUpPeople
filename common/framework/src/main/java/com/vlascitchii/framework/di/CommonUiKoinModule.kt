package com.vlascitchii.framework.di

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import org.koin.core.module.Module
import org.koin.core.qualifier.named
import org.koin.dsl.module

object DispatcherIO

val commonUiCoinModule: Module = module {
    single<CoroutineDispatcher>(qualifier = named<DispatcherIO>()) {
        Dispatchers.IO }
}