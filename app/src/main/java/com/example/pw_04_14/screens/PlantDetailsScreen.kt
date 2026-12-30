package com.example.pw_04_14.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pw_04_14.components.InfoRow
import com.example.pw_04_14.components.ScreenTitle
import com.example.pw_04_14.data.BiogasPlant

@Composable
fun PlantDetailsScreen(plant: BiogasPlant?, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        if (plant == null) {
            ScreenTitle("Установку не знайдено")
        } else {
            ScreenTitle(plant.name)
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    InfoRow("Тип:", plant.type)
                    InfoRow("Стан:", plant.status)
                    InfoRow("Потужність:", String.format("%.0f кВт", plant.power))
                    InfoRow("Широта:", "${plant.latitude}")
                    InfoRow("Довгота:", "${plant.longitude}")
                    Text(plant.description, modifier = Modifier.padding(top = 8.dp))
                }
            }
        }
        Button(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Назад до списку")
        }
    }
}
