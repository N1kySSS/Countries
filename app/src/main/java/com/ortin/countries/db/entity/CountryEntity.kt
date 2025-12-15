package com.ortin.countries.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.ortin.countries.domain.model.CountryBaseModel
import com.ortin.countries.domain.model.CurrencyModel
import com.ortin.countries.domain.model.FlagsModel
import com.ortin.countries.domain.model.NameModel

@Entity(tableName = "apod_table")
data class CountryEntity(
    @PrimaryKey(autoGenerate = false)
    val name: String,
    val flag: String,
    val startOfWeek: String,
    val currencies: String,
    val capital: String,
    val region: String,
    val language: String,
    val area: Double,
    val flagEmoji: String,
    val population: Long
)

fun CountryEntity.toModel() = CountryBaseModel(
    flags = FlagsModel(
        png = flag,
        svg = "",
        alt = null
    ),
    startOfWeek = startOfWeek,
    name = NameModel(
        common = name,
        official = "",
        nativeName = emptyMap()
    ),
    currencies = mapOf(
        "currency" to CurrencyModel(
            name = currencies,
            symbol = null
        )
    ),
    capital = listOf(capital),
    region = region,
    languages = mapOf("language" to language),
    area = area,
    flag = flag,
    population = population
)
