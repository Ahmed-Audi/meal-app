

package com.example.meal.model


import com.example.meal.R

data class Meal(val name: String, val image: Int, val calories: String)

val breakfastMeals = listOf(
    Meal("Foul", R.drawable.foul, "320 cal"),
    Meal("Falafel", R.drawable.flafel, "280 cal"),
    Meal("Omelette", R.drawable.omelette, "250 cal")
)

val lunchMeals = listOf(
    Meal("Mansaf", R.drawable.mansaf, "650 cal"),
    Meal("Maqluba", R.drawable.maqluba, "580 cal"),
    Meal("Kabsa", R.drawable.kabsa, "600 cal")
)

val dinnerMeals = listOf(
    Meal("Shawarma", R.drawable.shawerma, "450 cal"),
    Meal("Fatteh", R.drawable.fatteh, "400 cal"),
    Meal("Hummus", R.drawable.hummus, "300 cal")
)