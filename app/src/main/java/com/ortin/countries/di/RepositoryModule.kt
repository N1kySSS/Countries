package com.ortin.countries.di

import com.ortin.countries.data.repoImpl.CountryRepositoryImpl
import com.ortin.countries.domain.repository.CountriesRepository
import org.koin.dsl.module

val repositoryModule = module {
    single<CountriesRepository> { CountryRepositoryImpl(get(), get()) }
}
