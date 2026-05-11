package com.example.recetascocina.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.ButtonDefaults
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
fun RecetaDetalleScreen(
    receta: ModeloReceta,
    onRegresar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF7F0))
            .verticalScroll(rememberScrollState())
    ) {
        Box {

            AsyncImage(
                model = receta.imagen,
                contentDescription = receta.nombre,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp),
                contentScale = ContentScale.Crop
            )

            /*Image(
                painter = painterResource(id = R.drawable.images),
                contentDescription = "Imagen de receta",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp),
                contentScale = ContentScale.Crop
            )*/

            Image(
                painter = painterResource(id = R.drawable.backwhite),
                contentDescription = "Regresar",
                modifier = Modifier
                    .size(58.dp)
                    .align(Alignment.TopStart)
                    .padding(8.dp)
            )

            Image(
                painter = painterResource(id = R.drawable.fav),
                contentDescription = "Regresar",
                modifier = Modifier
                    .size(58.dp)
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
            )
        }

        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = receta.nombre,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${receta.categoria}",
                    fontSize = 14.sp,
                    color = Color.DarkGray
                )

                Spacer(modifier = Modifier.width(14.dp))

                Text(
                    text = "${receta.pais}",
                    fontSize = 14.sp,
                    color = Color.DarkGray
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Ingredientes",
                fontSize = 17.sp,
                color = Color(0xFFFF5A00),
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "• 250 g de spaghetti\n• 200 g de carne molida\n• 1 taza de salsa de tomate\n• Aceite de oliva\n• Sal y pimienta al gusto",
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = receta.instrucciones,
                fontSize = 17.sp,
                color = Color(0xFFFF5A00),
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Cocina la pasta en agua con sal. En una sartén, prepara la salsa con los ingredientes y mezcla todo antes de servir.",
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            OutlinedButton(
                onClick = { onRegresar() },
                modifier = Modifier. fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color(0xFFFF5A00)
                )
            ) {
                Text(text = "Volver a recetas")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRecetaDetalleScreen() {
    RecetaDetalleScreen(
        receta = ModeloReceta(
            id = "1",
            nombre = "Spaghetti Bolognesa",
            categoria = "Pasta",
            pais = "Italia",
            instrucciones = "bla",
            imagen = "https://www.themealdb.com/images/media/meals/ustsqw1468250014.jpg"
        ),
        onRegresar = {}
    )
}
