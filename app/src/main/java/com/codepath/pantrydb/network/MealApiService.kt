package com.codepath.pantrydb.network

import com.codepath.pantrydb.model.MealDetailResponse
import com.codepath.pantrydb.model.MealsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {

    // Search for meals by name — e.g. searchMeals("chicken") returns all chicken dishes
    @GET("search.php")
    suspend fun searchMeals(@Query("s") query: String): MealsResponse

    // Filter meals by category — e.g. filterByCategory("Seafood")
    @GET("filter.php")
    suspend fun filterByCategory(@Query("c") category: String): MealsResponse

    // Get full details for a single meal by its ID
    @GET("lookup.php")
    suspend fun getMealById(@Query("i") id: String): MealDetailResponse
}
