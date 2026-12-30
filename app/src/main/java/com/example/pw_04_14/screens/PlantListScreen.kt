package com.example.pw_04_14.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pw_04_14.components.PlantCard
import com.example.pw_04_14.components.PlantMap
import com.example.pw_04_14.components.ScreenTitle
import com.example.pw_04_14.data.BiogasPlant
import com.example.pw_04_14.viewmodel.PlantViewModel

@Composable
fun PlantListScreen(viewModel: PlantViewModel, onDetails: (Int) -> Unit) {
    val plants by viewModel.plants.collectAsState()
    val selectedPlant by viewModel.selectedPlant.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        ScreenTitle("Біогазові установки")

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isLargeScreen = maxWidth > 600.dp

            if (isLargeScreen) {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    PlantList(plants, selectedPlant, viewModel, onDetails, Modifier.weight(1f))
                    PlantMap(
                        plants = plants,
                        selectedPlant = selectedPlant,
                        onSelect = { viewModel.selectPlant(it) },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    )
                }
            } else {
                Column {
                    PlantMap(
                        plants = plants,
                        selectedPlant = selectedPlant,
                        onSelect = { viewModel.selectPlant(it) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                    )
                    PlantList(plants, selectedPlant, viewModel, onDetails, Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun PlantList(
    plants: List<BiogasPlant>,
    selectedPlant: BiogasPlant?,
    viewModel: PlantViewModel,
    onDetails: (Int) -> Unit,
    modifier: Modifier
) {
    val listState = rememberLazyListState()

    LaunchedEffect(selectedPlant) {
        val index = plants.indexOf(selectedPlant)
        if (index != -1) {
            listState.animateScrollToItem(index)
        }
    }

    LazyColumn(state = listState, modifier = modifier) {
        items(plants, key = { it.id }) { plant ->
            PlantCard(
                plant = plant,
                isSelected = plant == selectedPlant,
                onClick = { viewModel.selectPlant(plant) },
                onDetails = { onDetails(plant.id) }
            )
        }
    }
}
