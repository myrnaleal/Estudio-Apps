package com.example.recetascocina.navegacion

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recetascocina.Screens.FavoritosScreen
import com.example.recetascocina.Screens.PantallaInicio
import com.example.recetascocina.Screens.RecetaDetalleScreen
import com.example.recetascocina.Screens.RecetasListScreen
import com.example.recetascocina.viewmodel.RecetaViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val recetaViewModel: RecetaViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "inicio"
    ) {
        composable("inicio") {
            PantallaInicio(
                onIrARecetas = {
                    navController.navigate("lista_recetas")
                }
            )
        }

        composable("lista_recetas") {
            RecetasListScreen(
                onVerDetalle = { id ->
                    navController.navigate("detalle_receta/$id")
                },
                onIrFavoritos = {
                    navController.navigate("favoritos")
                }
            )
        }

        composable("favoritos") {
            FavoritosScreen(
                onVerDetalle = { id ->
                    navController.navigate("detalle_receta/$id")
                },
                onRegresar = {
                    navController.popBackStack()
                }
            )
        }

        composable("detalle_receta/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")

            val recetaSeleccionada = recetaViewModel.recetas.find { receta ->
                receta.id == id
            }

            if (recetaSeleccionada != null) {
                RecetaDetalleScreen(
                    receta = recetaSeleccionada,
                    onRegresar = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}