package com.example.rxretrofit.domain.repository

import com.example.rxretrofit.domain.model.Meal
import io.reactivex.rxjava3.core.Observable

interface MealRepository {

    fun search(q: String): Observable<List<Meal>>
}