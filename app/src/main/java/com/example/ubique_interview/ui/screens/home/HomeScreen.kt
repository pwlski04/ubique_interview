package com.example.ubique_interview.ui.screens.home

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Umbrella
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ubique_interview.data.MeasurementTypes
import com.example.ubique_interview.data.WeatherRepository
import com.example.ubique_interview.data.WeatherStation
import com.example.ubique_interview.data.local.Storage

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

@Composable
fun HomeScreen() {
    val context = LocalContext.current
    val viewModel: HomeViewModel = viewModel(factory = viewModelFactory { initializer { HomeViewModel(
        WeatherRepository(storage = Storage(context.dataStore))) } })

    val stationList: List<WeatherStation> = viewModel.stationList.collectAsStateWithLifecycle().value

    Column(Modifier.fillMaxSize().padding(16.dp)){
        LazyColumn(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)){
            items (stationList) { station ->
                StationEntry(station)
            }
        }
    }
}

@Composable
fun StationEntry(station: WeatherStation){
    val measurements: MeasurementTypes? = station.measurementTypes

    Card(Modifier.fillMaxWidth()){
        Row(Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.SpaceBetween){
            Text(station.name ?: "Unknown station")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
                if (measurements == null) {
                    Text("No measurements found")
                } else {
                    Icon(
                        Icons.Default.Thermostat,
                        tint =
                            if (measurements.temperature == null) Color(128, 128, 128)
                            else {
                                if (measurements.temperature) Color(0, 255, 128)
                                else Color(255, 0, 0)
                             },
                            contentDescription = "Temperature"
                    )
                    Icon(Icons.Default.WbSunny,
                        tint =
                            if (measurements.sunshine == null) Color(128, 128, 128)
                            else {
                                if (measurements.sunshine) Color(0, 255, 128)
                                else Color(255, 0, 0)
                            },
                        contentDescription = "Sun"
                    )
                    Icon(Icons.Default.Umbrella,
                        tint =
                            if (measurements.precipitation == null) Color(128, 128, 128)
                            else {
                                if (measurements.precipitation) Color(0, 255, 128)
                                else Color(255, 0, 0)
                            },
                        contentDescription = "Rain")
                }
            }
        }
    }
}