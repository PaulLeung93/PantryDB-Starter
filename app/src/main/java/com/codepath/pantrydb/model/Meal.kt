package com.codepath.pantrydb.model

// Represents one item in a list result.
//
// The search endpoint (search.php?s=) returns full objects with category and area.
// The filter endpoint (filter.php?c=) returns only idMeal, strMeal, and strMealThumb.
// Both map to this same class — strCategory and strArea will simply be null for filter results.
data class Meal(
    val idMeal: String,
    val strMeal: String,
    val strMealThumb: String,
    val strCategory: String? = null,
    val strArea: String? = null
)

data class MealsResponse(
    val meals: List<Meal>?
)
