package com.example.moviles.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Color dorado personalizado
val GoldColor = Color(color = 0xFFFFC61F)

@Preview(showBackground = true) // Vista previa
@Composable
fun Modificador (){

    Text(
        text = "hola como estaaan", // Texto que se muestra

        modifier = Modifier
            .background(Color(0xFFE389A5)) // Fondo rosa
            .padding(8.dp) // Espacio interno
            //.background(Color.White) // Otro fondo (comentado)
            .padding(vertical = 14.dp) // Espacio arriba y abajo
            //.alpha(0.5f) // Transparencia (comentado)
            //.blur(0.8.dp) // Desenfoque (comentado)
            //.border(2.dp, Color.DarkGray) // Borde (comentado)
            //.shadow(20.dp) // Sombra (comentado)
            .rotate(180f), // Rota el texto 180 grados

        color = GoldColor, // Color del texto
        fontSize = 12.sp // Tamaño del texto
    )
}