package com.ortin.countries.data.repoImpl

import com.ortin.countries.data.dto.CountryDTO
import com.ortin.countries.data.dto.toEntity
import com.ortin.countries.data.dto.toModel
import com.ortin.countries.db.dao.CountryDAO
import com.ortin.countries.db.entity.toModel
import com.ortin.countries.domain.model.CountryBaseModel
import com.ortin.countries.domain.repository.CountriesRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

internal class CountryRepositoryImpl(
    private val client: HttpClient,
    private val countryDAO: CountryDAO
) : CountriesRepository {
    override suspend fun getAllCountries(): Result<List<CountryBaseModel>> =
        runCatching {
            val remoteCountries = client.get("/v3.1/all") {
                parameter(
                    "fields",
                    "area,capital,name,flag,flags,languages,population,startOfWeek,region,currencies"
                )
            }.body<List<CountryDTO>>()

            countryDAO.insertCountry(
                remoteCountries.map { it.toEntity() }
            )

            remoteCountries.map { it.toModel() }
        }.recoverCatching {
            countryDAO
                .getAllCountries()
                .map { it.toModel() }
        }


    override suspend fun getCountriesByName(
        name: String
    ): Result<List<CountryBaseModel>> =
        runCatching {
            val remoteCountries = client
                .get("/v3.1/name/$name")
                .body<List<CountryDTO>>()

            remoteCountries.map { it.toModel() }
        }.recoverCatching {
            countryDAO
                .getCountriesByName(name)
                .map { it.toModel() }
        }
}
