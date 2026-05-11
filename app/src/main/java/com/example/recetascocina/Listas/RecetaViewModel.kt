package com.example.recetascocina.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetascocina.ModeloReceta
import com.example.recetascocina.api.RetrofitInstance
import com.example.recetascocina.data.FavoritosDataStore
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class RecetaViewModel(application: Application) : AndroidViewModel(application) {

    var recetas by mutableStateOf<List<ModeloReceta>>(emptyList())
        private set

    var cargando by mutableStateOf(true)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    private val favoritosDataStore = FavoritosDataStore(application)

    var favoritos by mutableStateOf<Set<String>>(emptySet())
        private set

    init {
        cargarRecetas()
        observarFavoritos()
    }
    private fun observarFavoritos() {
        viewModelScope.launch {
            favoritosDataStore.favoritos.collectLatest { ids ->
                favoritos = ids
            }
        }
    }

    fun cambiarFavorito(id: String) {
        viewModelScope.launch {
            if (favoritos.contains(id)) {
                favoritosDataStore.quitarFavorito(id)
            } else {
                favoritosDataStore.guardarFavorito(id)
            }
        }
    }

    fun esFavorito(id: String): Boolean {
        return favoritos.contains(id)
    }

    private fun cargarRecetas() {
        viewModelScope.launch {
            try {
                cargando = true

                val respuesta = RetrofitInstance.api.obtenerRecetas()

                recetas = respuesta.meals?.map { meal ->
                    ModeloReceta(
                        id = meal.idMeal,
                        nombre = meal.strMeal,
                        categoria = meal.strCategory ?: "Sin categoría",
                        pais = meal.strArea ?: "Sin país",
                        imagen = meal.strMealThumb ?: "",
                        instrucciones = meal.strInstructions ?: "Sin instrucciones disponibles"
                    )
                } ?: emptyList()

                error = null
            } catch (e: Exception) {
                error = "Error al cargar recetas"
            } finally {
                cargando = false
            }
        }
    }
}