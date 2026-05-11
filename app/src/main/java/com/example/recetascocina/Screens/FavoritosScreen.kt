package com.example.recetascocina.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recetascocina.R
import com.example.recetascocina.componentes.RecetaCard
import com.example.recetascocina.viewmodel.RecetaViewModel

@Composable
fun FavoritosScreen(
    onVerDetalle: (String) -> Unit,
    onRegresar: () -> Unit
) {
    val viewModel: RecetaViewModel = viewModel()

    val recetasFavoritas = viewModel.recetas.filter { receta ->
        viewModel.esFavorito(receta.id)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEFD8C6))
    ) {
        HeaderFavoritos(
            onRegresar = onRegresar
        )

        if (recetasFavoritas.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No tienes recetas favoritas",
                    fontSize = 18.sp,
                    color = Color.DarkGray
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(recetasFavoritas) { receta ->
                    RecetaCard(
                        receta = receta,
                        esFavorita = true,
                        onFavoritoClick = {
                            viewModel.cambiarFavorito(receta.id)
                        },
                        onVerDetalle = {
                            onVerDetalle(receta.id)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun HeaderFavoritos(
    onRegresar: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(Color(0xFFFF5A00))
            .padding(horizontal = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.backwhite),
            contentDescription = "Regresar",
            modifier = Modifier
                .size(32.dp)
                .clickable {
                    onRegresar()
                }
        )

        Spacer(modifier = Modifier.width(20.dp))

        Text(
            text = "Recetas favoritas",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}