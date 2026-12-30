package com.example.pw_04_14.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.pw_04_14.data.BiogasPlant
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun PlantMap(
    plants: List<BiogasPlant>,
    selectedPlant: BiogasPlant?,
    onSelect: (BiogasPlant) -> Unit,
    modifier: Modifier = Modifier
) {
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(49.0, 31.0), 5f)
    }

    GoogleMap(
        modifier = modifier,
        cameraPositionState = cameraPositionState
    ) {
        LaunchedEffect(selectedPlant) {
            if (selectedPlant != null) {
                val position = LatLng(selectedPlant.latitude, selectedPlant.longitude)
                cameraPositionState.animate(CameraUpdateFactory.newLatLngZoom(position, 8f))
            }
        }

        for (plant in plants) {
            key(plant.id) {
                val markerState = remember { MarkerState(LatLng(plant.latitude, plant.longitude)) }
                val color = if (plant == selectedPlant) {
                    BitmapDescriptorFactory.HUE_GREEN
                } else {
                    BitmapDescriptorFactory.HUE_RED
                }
                Marker(
                    state = markerState,
                    title = plant.name,
                    icon = BitmapDescriptorFactory.defaultMarker(color),
                    onClick = {
                        onSelect(plant)
                        false
                    }
                )
            }
        }
    }
}
