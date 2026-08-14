package com.example.ubique_interview.ui.screens.home

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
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

    Column(Modifier.fillMaxSize()){
        Text("Hello world")
        LazyColumn(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)){
            items (stationList) { station ->
                StationEntry(station)
            }
        }
    }
}

@Composable
fun StationEntry(station: WeatherStation){
    Card(Modifier.fillMaxWidth()){
        Text(station.name ?: "Unknown station")
    }
}