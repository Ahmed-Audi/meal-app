package com.example.meal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.meal.model.*
import com.example.meal.ui.screens.*
import com.example.meal.ui.theme.MealTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MealTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF0D0D0D)
                ) {
                    MealSuggestionApp()
                }
            }
        }
    }
}

@Composable
fun MealSuggestionApp() {
    var currentScreen by remember { mutableStateOf("splash") }
    var selectedType by remember { mutableStateOf("") }
    var currentMeal by remember { mutableStateOf<Meal?>(null) }
    var selectedIndex by remember { mutableStateOf(0) }

    when (currentScreen) {
        "splash" -> SplashScreen(onStart = { currentScreen = "login" })
        "login" -> LoginScreen(
            onLoginClick = { currentScreen = "main" },
            onSignUpClick = { currentScreen = "signup" }
        )
        "signup" -> SignUpScreen(
            onSignUpClick = { currentScreen = "main" },
            onLoginClick = { currentScreen = "login" }
        )
        "main" -> MainScreen(
            selectedType = selectedType,
            currentMeal = currentMeal,
            onSearchClick = { currentScreen = "search" },
            onTypeSelected = { type ->
                selectedType = type
                selectedIndex = 0
                currentMeal = when (type) {
                    "Breakfast" -> breakfastMeals[0]
                    "Lunch" -> lunchMeals[0]
                    else -> dinnerMeals[0]
                }
            },
            onSuggest = {
                val list = when (selectedType) {
                    "Breakfast" -> breakfastMeals
                    "Lunch" -> lunchMeals
                    else -> dinnerMeals
                }
                selectedIndex = (selectedIndex + 1) % list.size
                currentMeal = list[selectedIndex]
            }
        )
        "search" -> SearchScreen(onBackClick = { currentScreen = "main" })
    }
}