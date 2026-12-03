package com.example.composedemo.littlelemon

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.composedemo.TopAppBar
import com.example.composedemo.data.DishRepository
import com.example.composedemo.littlelemon.UpperPanel

@Composable
fun HomeScreen(navController: NavHostController) {
    Column {
        UpperPanel()
        LowerPanel(navController, DishRepository.dishes)
    }
}
