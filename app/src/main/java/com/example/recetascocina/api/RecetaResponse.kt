package com.example.recetascocina.api

data class RecetaResponse(
    val meals: List<Meal>?
)

data class Meal(
    val idMeal: String,
    val strMeal: String,
    val strCategory: String?,
    val strArea: String?,
    val strMealThumb: String?,
    val strInstructions: String?
)