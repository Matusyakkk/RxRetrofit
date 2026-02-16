package com.example.rxretrofit.di

import com.example.rxretrofit.data.remote.TheMealDbApi
import com.example.rxretrofit.data.repository.MealRepositoryImpl
import com.example.rxretrofit.domain.repository.MealRepository
import com.example.rxretrofit.domain.usecase.search_meal.SearchMealUseCase

object AppModule {

    // API
    private val api: TheMealDbApi by lazy {
        RetrofitInstance.api
    }

    // Repository
    private val mealRepository: MealRepository by lazy {
        MealRepositoryImpl(api)
    }

    // UseCase
    val searchMealUseCase: SearchMealUseCase by lazy {
        SearchMealUseCase(mealRepository)
    }
}