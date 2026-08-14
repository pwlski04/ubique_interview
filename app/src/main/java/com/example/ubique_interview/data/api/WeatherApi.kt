package com.example.ubique_interview.data.api

import com.example.ubique_interview.data.WeatherResponse
import retrofit2.http.GET

interface WeatherApi {
    @GET("weatherstations_sample.json")
    suspend fun getStations(): WeatherResponse
}