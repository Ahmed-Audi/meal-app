package com.example.meal.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.meal.R
import com.example.meal.model.Meal
import com.example.meal.model.breakfastMeals
import com.example.meal.model.dinnerMeals
import com.example.meal.model.lunchMeals
import com.example.meal.ui.theme.BackgroundDark
import com.example.meal.ui.theme.BorderDark
import com.example.meal.ui.theme.CardDark
import com.example.meal.ui.theme.BlueDeep
import com.example.meal.ui.theme.OrangeLight
import com.example.meal.ui.theme.SurfaceDark
import com.example.meal.ui.theme.White

data class MealWithType(val meal: Meal, val type: String)

@Composable
fun SearchScreen(onBackClick: () -> Unit) {
    var query by remember { mutableStateOf("") }

    val allMeals = remember {
        breakfastMeals.map { MealWithType(it, "Breakfast") } +
                lunchMeals.map { MealWithType(it, "Lunch") } +
                dinnerMeals.map { MealWithType(it, "Dinner") }
    }

    val filtered = allMeals.filter {
        it.meal.name.contains(query, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(BlueDeep, OrangeLight)
                    )
                )
                .padding(20.dp)
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.search_title),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.align(Alignment.Center)
                )
                TextButton(
                    onClick = onBackClick,
                    modifier = Modifier.align(Alignment.CenterEnd)
                ) {
                    Text(
                        text = stringResource(R.string.back),
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(SurfaceDark)
            ) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = {
                        Text(
                            text = stringResource(R.string.search_hint),
                            color = White.copy(alpha = 0.6f)
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = White,
                        unfocusedBorderColor = White.copy(alpha = 0.3f),
                        focusedTextColor = White,
                        unfocusedTextColor =White,
                        cursorColor = White,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent
                    ),
                    leadingIcon = {
                        Text(text = "🔍", fontSize = 16.sp)
                    },
                    singleLine = true
                )
            }
        }

        Text(
            text = if (query.isEmpty()) stringResource(R.string.all_meals)
            else stringResource(R.string.results) + " (${filtered.size})",
            color = White.copy(alpha = 0.4f),
            fontSize = 11.sp,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
        )

        LazyColumn(
            modifier = Modifier.padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(filtered) { item ->
                MealSearchItem(mealWithType = item)
            }
        }
    }
}

@Composable
fun MealSearchItem(mealWithType: MealWithType) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(SurfaceDark)
            .border(1.dp, CardDark, RoundedCornerShape(16.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
                .background(CardDark),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = mealWithType.meal.image),
                contentDescription = mealWithType.meal.name,
                modifier = Modifier.size(50.dp),
                contentScale = ContentScale.Crop
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = mealWithType.meal.name,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = "🔥 ${mealWithType.meal.calories}",
                color = OrangeLight,
                fontSize = 11.sp
            )
        }

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(CardDark)
                .border(1.dp, BorderDark, RoundedCornerShape(10.dp))
                .padding(horizontal = 8.dp, vertical = 3.dp)
        ) {
            Text(
                text = mealWithType.type,
                color = OrangeLight,
                fontSize = 10.sp
            )
        }
    }
}