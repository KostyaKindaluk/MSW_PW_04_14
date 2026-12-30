package com.example.pw_04_14.viewmodel

import androidx.lifecycle.ViewModel
import com.example.pw_04_14.data.BiogasPlant
import com.example.pw_04_14.data.getBiogasPlants
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PlantViewModel : ViewModel() {
    private val _plants = MutableStateFlow(getBiogasPlants())
    val plants: StateFlow<List<BiogasPlant>> = _plants.asStateFlow()

    private val _selectedPlant = MutableStateFlow<BiogasPlant?>(null)
    val selectedPlant: StateFlow<BiogasPlant?> = _selectedPlant.asStateFlow()

    fun selectPlant(plant: BiogasPlant) {
        _selectedPlant.value = plant
    }

    fun findPlant(plantId: Int?): BiogasPlant? {
        return _plants.value.find { it.id == plantId }
    }
}
