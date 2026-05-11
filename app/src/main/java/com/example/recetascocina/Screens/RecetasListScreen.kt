package com.example.recetascocina.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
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
fun RecetasListScreen(
    onVerDetalle: (String) -> Unit,
    onIrFavoritos: () -> Unit
) {

    val viewModel: RecetaViewModel = viewModel()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEFD8C6))
    ) {
        when {
            viewModel.cargando -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            viewModel.error != null -> {
                Text(
                    text = viewModel.error ?: "Error desconocido",
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            else -> {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {

                    HeaderRecetas(
                        onIrFavoritos = onIrFavoritos
                    )

                    LazyColumn(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(viewModel.recetas) { receta ->
                            RecetaCard(
                                receta = receta,
                                esFavorita = viewModel.esFavorito(receta.id),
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
    }
}

@Composable
fun HeaderRecetas(
    onIrFavoritos: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(Color(0xFFFF5A00))
            .padding(horizontal = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "☰",
            color = Color.White,
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.width(20.dp))

        Text(
            text = "Recetas disponibles",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )

        Image(
            painter = painterResource(id = R.drawable.fav),
            contentDescription = "Favoritos",
            modifier = Modifier
                .size(28.dp)
                .clickable {
                    onIrFavoritos()
                }
        )
    }
}