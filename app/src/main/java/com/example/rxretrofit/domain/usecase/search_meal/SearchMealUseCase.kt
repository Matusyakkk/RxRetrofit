package com.example.rxretrofit.domain.usecase.search_meal

import com.example.rxretrofit.domain.model.Meal
import com.example.rxretrofit.domain.repository.MealRepository
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.schedulers.Schedulers

class SearchMealUseCase(
    private val mealRepository: MealRepository
) {
    operator fun invoke(query: String): Observable<List<Meal>> {
        return mealRepository.search(query)
            .subscribeOn(Schedulers.io())
    }
}