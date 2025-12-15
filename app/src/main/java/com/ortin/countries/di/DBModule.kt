package com.ortin.countries.di

import com.ortin.countries.db.MainDB
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val mainDBModule = module {
    single {
        MainDB.createDB(androidContext())
    }

    single {
        get<MainDB>().countryDAO
    }
}
