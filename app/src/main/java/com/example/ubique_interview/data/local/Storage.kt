package com.example.ubique_interview.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.ubique_interview.data.WeatherStation
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json

class Storage(private val dataStore: DataStore<Preferences>) {
    private val key = stringPreferencesKey("stored_stations")

    val storedStations: Flow<List<WeatherStation>> = dataStore.data.map { prefs ->
        prefs[key]?.let { runCatching { Json.decodeFromString<List<WeatherStation>>(it) }.getOrNull() } ?: emptyList()
    }

    suspend fun store(stationsList: List<WeatherStation>) {
        dataStore.edit { prefs ->
            prefs[key] = Json.encodeToString(stationsList)
        }
    }
}