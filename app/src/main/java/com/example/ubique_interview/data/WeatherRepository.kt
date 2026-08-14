package com.example.ubique_interview.data

import com.example.ubique_interview.data.api.Network
import com.example.ubique_interview.data.api.WeatherApi
import com.example.ubique_interview.data.local.Storage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WeatherRepository(
    private val api: WeatherApi = Network.weatherApi,
    private val decryptionService: DecryptionService = DecryptionService(),
    private val storage: Storage
) {
    val stations: Flow<List<WeatherStation>> = storage.storedStations.map { stations ->
        stations.map { station -> station.copy(name = decryptionService.decrypt(station.name))}
    }

    suspend fun refresh() {
        val new = api.getStations().weatherStations

        if (new.isNullOrEmpty()) return
        storage.store(new)
    }
}