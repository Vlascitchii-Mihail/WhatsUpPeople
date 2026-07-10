package com.vlascitchii.whatsuppeople

import android.app.Application
import com.vlascitchii.chat.di.chatModule
import com.vlascitchii.domain.di.domainKoinModule
import com.vlascitchii.repository.di.repositoryKoinModule
import com.vlascitchii.websocket.di.websocketKoinModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.plugin.module.dsl.startKoin

class WhatsUpPeopleApp: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin<WhatsUpPeopleApp> {
            androidLogger()
            androidContext(this@WhatsUpPeopleApp)
            modules(
                repositoryKoinModule,
                websocketKoinModule,
                chatModule,
                domainKoinModule
            )
        }
    }
}