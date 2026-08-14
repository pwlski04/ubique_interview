package com.example.ubique_interview.data

import kotlinx.serialization.Serializable

@Serializable
data class WeatherResponse(
    val weatherStations: List<WeatherStation>? = emptyList()
)

@Serializable
data class WeatherStation(
    val location: Location? = null,
    val measurementTypes: MeasurementTypes? = null,
    val name: String? = null
)

@Serializable
data class MeasurementTypes(
    val precipitation: Boolean? = null,
    val sunshine: Boolean? = null,
    val temperature: Boolean? = null
)

@Serializable
data class Location(
    val altitude: String,
    val latitude: Double,
    val longitude: Double
)