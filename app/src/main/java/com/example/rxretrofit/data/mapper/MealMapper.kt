package com.example.rxretrofit.data.mapper

import com.example.rxretrofit.data.remote.dto.MealDto
import com.example.rxretrofit.domain.model.Meal

fun MealDto.toDomain(): Meal {
    return Meal(
        id = idMeal,
        name = strMeal,
        category = strCategory,
        area = strArea,
        instructions = strInstructions,
        thumbnail = strMealThumb,
        youtubeUrl = strYoutube,
    )
}