package com.example.composedemo.littlelemon

interface Destinations {
    val route: String
}

object DishDetails : Destinations {
    override val route = "Menu"
    const val ARG_DISH_ID = "dishId"
}
