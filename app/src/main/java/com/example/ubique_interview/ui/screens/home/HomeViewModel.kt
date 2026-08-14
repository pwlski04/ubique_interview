package com.example.ubique_interview.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ubique_interview.data.WeatherRepository
import com.example.ubique_interview.data.WeatherStation
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: WeatherRepository): ViewModel() {
    val stationList: StateFlow<List<WeatherStation>> = repository.stations.stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            repository.refresh()
        }
    }
}