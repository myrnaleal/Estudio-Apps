package com.example.recetascocina.componentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.recetascocina.ModeloReceta
import com.example.recetascocina.R


@Composable
fun RecetaCard(
    receta: ModeloReceta,
    esFavorita: Boolean,
    onFavoritoClick: () -> Unit,
    onVerDetalle: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(225.dp)
            .padding(10.dp)
            .clickable { onVerDetalle() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF6E4D7)
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                AsyncImage(
                    model = receta.imagen,
                    contentDescription = receta.nombre,
                    modifier = Modifier
                        .width(145.dp)
                        .height(165.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )
                /*Image(
                    painter = painterResource(id = R.drawable.images),
                    contentDescription = "Imagen de receta",
                    modifier = Modifier
                        .width(145.dp)
                        .height(165.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )*/

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = receta.nombre,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = receta.categoria,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(R.drawable.baseline_flag_24),
                            contentDescription = "Bandera",
                            modifier = Modifier.size(15.dp)
                        )

                        Spacer(modifier = Modifier.width(6.dp))

                        Text(
                            text = receta.pais,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            Image(
                painter = painterResource(
                    id = if (esFavorita) R.drawable.fave else R.drawable.fav
                ),
                contentDescription = "Favorito",
                modifier = Modifier
                    .size(24.dp)
                    .align(Alignment.TopEnd)
                    .clickable {
                        onFavoritoClick()
                    }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRecetaCard() {
    RecetaCard(
        receta = ModeloReceta(
            id = "1",
            nombre = "Spicy Arrabiata Penne",
            categoria = "Vegetarian",
            pais = "Italian",
            instrucciones = "Texto de prueba",
            imagen = "https://www.themealdb.com/images/media/meals/ustsqw1468250014.jpg"
        ),
        esFavorita = false,
        onFavoritoClick = {},
        onVerDetalle = {}
    )
}