package com.ortin.countries.domain.model

data class CountryBaseModel(
    val flags: FlagsModel,
    val startOfWeek: String,
    val name: NameModel,
    val currencies: Map<String, CurrencyModel>,
    val capital: List<String>,
    val region: String,
    val languages: Map<String, String>,
    val area: Double,
    val flag: String,
    val population: Long
)

data class FlagsModel(
    val png: String,
    val svg: String,
    val alt: String?
)

data class NameModel(
    val common: String,
    val official: String,
    val nativeName: Map<String, NativeNameModel>
)

data class NativeNameModel(
    val official: String,
    val common: String
)

data class CurrencyModel(
    val name: String,
    val symbol: String?
)
