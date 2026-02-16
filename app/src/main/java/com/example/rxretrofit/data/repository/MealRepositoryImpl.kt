package com.example.rxretrofit.data.repository

import com.example.rxretrofit.data.mapper.toDomain
import com.example.rxretrofit.data.remote.TheMealDbApi
import com.example.rxretrofit.domain.repository.MealRepository
import io.reactivex.rxjava3.core.Observable
import com.example.rxretrofit.domain.model.Meal

class MealRepositoryImpl(
    private val api: TheMealDbApi
) : MealRepository {

    override fun search(q: String): Observable<List<Meal>> {
        return api.search(q)
            .map { response ->
                response.meals
                    ?.map { it.toDomain() }
                    ?: emptyList()
            }
    }
}