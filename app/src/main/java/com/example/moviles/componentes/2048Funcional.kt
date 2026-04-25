package com.example.moviles.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun Pantalla204() {

    var tablero by remember { mutableStateOf(List(16) { 0 }) }
    var nombre by remember { mutableStateOf("") }
    var gameOver by remember { mutableStateOf(false) }

    val score = tablero.sum()
    val best = tablero.maxOrNull() ?: 0

    Column(
        modifier = Modifier
            .background(Color(0xFFFAF8EF))
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                "☰",
                fontSize = 28.sp,
                color = Color(0xFF776E65),
                modifier = Modifier.clickable {
                    // Aquí puedes navegar a la pantalla 01
                }
            )

            Text(
                "2048",
                fontSize = 56.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF776E65)
            )

            Text(
                "⟳",
                fontSize = 28.sp,
                color = Color(0xFF776E65),
                modifier = Modifier.clickable {
                    tablero = List(16) { 0 }
                    gameOver = false
                }
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // SCORE Y BEST
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            // SCORE
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(65.dp)
                    .background(
                        Color(0xFFEDEBE1),
                        RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "SCORE",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF776E65)
                    )

                    Text(
                        score.toString(),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF776E65)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            // BEST
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(65.dp)
                    .background(
                        Color(0xFFF7F6F2),
                        RoundedCornerShape(20.dp)
                    )
                    .border(
                        2.dp,
                        Color(0xFFE0DDD6),
                        RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "BEST",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF776E65)
                    )

                    Text(
                        best.toString(),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF776E65)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // TABLERO
        Box(
            modifier = Modifier
                .size(320.dp)
                .background(Color(0xFFBBADA0), RoundedCornerShape(16.dp))
                .padding(8.dp)
        ) {

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

                for (fila in 0 until 4) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        for (col in 0 until 4) {

                            val index = fila * 4 + col
                            val valor = tablero[index]

                            CajaInterna(
                                texto = if (valor == 0) "" else valor.toString(),
                                colorFondo = obtenerColor(valor)
                            ) {

                                if (!gameOver) {

                                    val nuevoValor =
                                        if (valor == 0) 2 else valor * 2

                                    if (nuevoValor > 2048) {
                                        gameOver = true
                                    }

                                    tablero = tablero.toMutableList().also {
                                        it[index] = nuevoValor
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (gameOver) {
            Text(
                "$nombre sigue participando",
                color = Color.Red,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(onClick = {
                tablero = List(16) { 0 }
                gameOver = false
            }) {
                Text("Play Again")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Ingresa tu nombre") }
        )
    }
}

@Composable
fun CajaInterna(
    texto: String,
    colorFondo: Color,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .size(70.dp)
            .background(colorFondo, RoundedCornerShape(12.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = texto,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
    }
}

fun obtenerColor(valor: Int): Color {
    return when (valor) {
        0 -> Color(0xFFCDC1B4)
        2 -> Color(0xFFEEE4DA)
        4 -> Color(0xFFEDE0C8)
        8 -> Color(0xFFF2B179)
        16 -> Color(0xFFF59563)
        32 -> Color(0xFFF67C5F)
        64 -> Color(0xFFF65E3B)
        128 -> Color(0xFFEDCF72)
        256 -> Color(0xFFEDCC61)
        512 -> Color(0xFFEDC850)
        1024 -> Color(0xFFEDC53F)
        2048 -> Color(0xFFEDC22E)
        else -> Color.Black
    }
}