package com.example.rxretrofit.presentation.meal_list

import com.example.rxretrofit.domain.model.Meal

data class MealUiModel(
    val id: String,
    val title: String,
    val imageUrl: String,
    val instructions: String
)

fun Meal.toUi(): MealUiModel {
    return MealUiModel(
        id = id,
        title = name,
        imageUrl = thumbnail,
        instructions = instructions
    )
}