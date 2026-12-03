package com.example.composedemo.data

import com.example.composedemo.R
import com.example.composedemo.model.Dish

object DishRepository {
    val dishes = listOf(
        Dish(
            1,
            "Greek Salad",
            "$12.99",
            "The famous Greek salad of crispy lettuce, peppers, olives, our Chicago ...",
            R.drawable.greeksalad
        ),
        Dish(
            2,
            "Lemon Dessert",
            "$8.99",
            "Traditional homemade lemon dessert.",
            R.drawable.lemondessert
        ),
        Dish(
            3,
            "Grilled Fish",
            "$20.00",
            "Fresh grilled fish served with lemon and herbs.",
            R.drawable.grilledfish
        ),
        Dish(
            4,
            "Pasta",
            "$15.50",
            "Classic Italian pasta with rich tomato sauce.",
            R.drawable.pasta
        )
    )
}
