package com.ortin.countries.presentation.navigation

import kotlinx.serialization.Serializable

object ScreenRoutes {
    const val MAIN_SCREEN = "main_screen"

    @Serializable
    data class DetailScreen(
        val flag: String,
        val startOfWeek: String,
        val name: String,
        val currencies: String,
        val capital: String,
        val region: String,
        val language: String,
        val area: Double,
        val flagEmoji: String,
        val population: Long
    )
}
