package com.example.rxretrofit.presentation.meal_list

data class MealListUiState(
    val isLoading: Boolean = false,
    val error: String = "",
    val results: List<MealUiModel> = emptyList<MealUiModel>()
)
