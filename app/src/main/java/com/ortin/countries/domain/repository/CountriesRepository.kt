package com.ortin.countries.domain.repository

import com.ortin.countries.domain.model.CountryBaseModel

interface CountriesRepository {
    suspend fun getAllCountries(): Result<List<CountryBaseModel>>

    suspend fun getCountriesByName(name: String): Result<List<CountryBaseModel>>
}
