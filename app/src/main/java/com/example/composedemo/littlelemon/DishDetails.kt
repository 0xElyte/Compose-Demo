package com.example.composedemo.littlelemon

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composedemo.data.DishRepository

@Composable
fun DishDetails(id: Int) {
    val dish = DishRepository.dishes.firstOrNull { it.id == id }

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        var counter by remember {
            mutableIntStateOf(1)
        }
        Text(text = dish?.name ?: "Dish", style = MaterialTheme.typography.displayMedium)

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            TextButton(onClick = { if (counter > 1) counter-- }) {
                Text(text = "-", style = MaterialTheme.typography.displayMedium)
            }
            Text(
                text = counter.toString(),
                style = MaterialTheme.typography.displayMedium,
                modifier = Modifier.padding(16.dp)
            )
            TextButton(onClick = { counter++ }) {
                Text(text = "+", style = MaterialTheme.typography.displayMedium)
            }
        }
    }
}
