package com.example.recetascocina.api

import retrofit2.http.GET

interface RecetaApi {

    @GET("search.php?s=")
    suspend fun obtenerRecetas(): RecetaResponse
}