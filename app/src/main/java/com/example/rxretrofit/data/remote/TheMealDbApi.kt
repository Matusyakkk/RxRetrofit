package com.example.rxretrofit.data.remote

import com.example.rxretrofit.data.remote.dto.MealResponse
import io.reactivex.rxjava3.core.Observable
import retrofit2.http.GET
import retrofit2.http.Query

interface TheMealDbApi {

    @GET("/api/json/v1/1/search.php")
    fun search(@Query("s") q: String): Observable<MealResponse>
}