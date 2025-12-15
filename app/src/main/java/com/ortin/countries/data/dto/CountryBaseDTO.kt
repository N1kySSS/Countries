package com.ortin.countries.data.dto

import com.ortin.countries.db.entity.CountryEntity
import com.ortin.countries.domain.model.CountryBaseModel
import com.ortin.countries.domain.model.CurrencyModel
import com.ortin.countries.domain.model.FlagsModel
import com.ortin.countries.domain.model.NameModel
import com.ortin.countries.domain.model.NativeNameModel
import kotlinx.serialization.Serializable

@Serializable
data class CountryDTO(
    val flags: FlagsDTO,
    val startOfWeek: String,
    val name: NameDTO,
    val currencies: Map<String, CurrencyDTO>,
    val capital: List<String>,
    val region: String,
    val languages: Map<String, String>,
    val area: Double,
    val flag: String,
    val population: Long
)

@Serializable
data class FlagsDTO(
    val png: String,
    val svg: String,
    val alt: String?
)

@Serializable
data class NameDTO(
    val common: String,
    val official: String,
    val nativeName: Map<String, NativeNameDTO>
)

@Serializable
data class NativeNameDTO(
    val official: String,
    val common: String
)

@Serializable
data class CurrencyDTO(
    val name: String,
    val symbol: String?
)

fun CountryDTO.toModel() = CountryBaseModel(
    flags = flags.toModel(),
    startOfWeek = startOfWeek,
    name = name.toModel(),
    currencies = currencies.mapValues { (_, dto) ->
        dto.toModel()
    },
    capital = capital,
    region = region,
    languages = languages,
    area = area,
    flag = flag,
    population = population
)

fun FlagsDTO.toModel() = FlagsModel(
    png = png,
    svg = svg,
    alt = alt
)

fun NameDTO.toModel() = NameModel(
    common = common,
    official = official,
    nativeName = nativeName.mapValues { (_, dto) ->
        dto.toModel()
    }
)

fun NativeNameDTO.toModel() = NativeNameModel(
    official = official,
    common = common
)

fun CurrencyDTO.toModel() = CurrencyModel(
    name = name,
    symbol = symbol
)

fun CountryDTO.toEntity() = CountryEntity(
    flag = flags.png,
    startOfWeek = startOfWeek,
    name = name.common,
    currencies = currencies.values.firstOrNull()?.let { fromCurrencyToString(it) } ?: "",
    capital = capital.firstOrNull() ?: "",
    region = region,
    language = languages.values.firstOrNull() ?: "",
    area = area,
    flagEmoji = flag,
    population = population
)

private fun fromCurrencyToString(input: CurrencyDTO): String = "${input.name} - ${input.symbol}"
