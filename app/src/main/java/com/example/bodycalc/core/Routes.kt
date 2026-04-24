package com.example.bodycalc.core

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    data object Input : Route

    @Serializable
    data class Result(
        val bmiScore: Double,
        val category: String,
        val minIdealWeight: Double,
        val maxIdealWeight: Double
    ) : Route
}
