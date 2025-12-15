package com.ortin.countries

import android.app.Application
import com.ortin.countries.di.mainDBModule
import com.ortin.countries.di.networkModule
import com.ortin.countries.di.presentationModule
import com.ortin.countries.di.repositoryModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@App)

            modules(
                networkModule,
                repositoryModule,
                presentationModule,
                mainDBModule
            )
        }
    }
}
