package com.example.moviles.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun PantallaGameOver() {

    Column(
        modifier = Modifier
            .fillMaxWidth(1f)
            .background(Color(0xFFFAF8EF)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Game Over",
            fontSize = 36.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF776E65)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "7000 points scored in 476 moves. 2 powerups used:",
            fontSize = 14.sp,
            color = Color(0xFF776E65)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Tablero()

        Spacer(modifier = Modifier.height(24.dp))

        Botones()
    }
}


@Composable
fun Tablero() {

    Box(
        modifier = Modifier
            .size(320.dp)
            .background(Color(0xFFBBADA0), RoundedCornerShape(16.dp))
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {

        Column {

            Fila1()
            Spacer(modifier = Modifier.height(12.dp))
            Fila2()
            Spacer(modifier = Modifier.height(12.dp))
            Fila3()
            Spacer(modifier = Modifier.height(12.dp))
            Fila4()
        }
    }
}


@Composable
fun Fila1() {
    Row {
        Cuadro("2", Color(0xFFEEE4DA))
        Espacio()
        Cuadro("32", Color(0xFFF67C5F))
        Espacio()
        Cuadro("2", Color(0xFFEEE4DA))
        Espacio()
        Cuadro("4", Color(0xFFEDE0C8))
    }
}

@Composable
fun Fila2() {
    Row {
        Cuadro("4", Color(0xFFEDE0C8))
        Espacio()
        Cuadro("64", Color(0xFFF65E3B))
        Espacio()
        Cuadro("4", Color(0xFFEDE0C8))
        Espacio()
        Cuadro("128", Color(0xFFEDCF72))
    }
}

@Composable
fun Fila3() {
    Row {
        Cuadro("8", Color(0xFFF2B179))
        Espacio()
        Cuadro("256", Color(0xFFEDCF72))
        Espacio()
        Cuadro("512", Color(0xFFEDCF72))
        Espacio()
        Cuadro("8", Color(0xFFF2B179))
    }
}

@Composable
fun Fila4() {
    Row {
        Cuadro("4", Color(0xFFEDE0C8))
        Espacio()
        Cuadro("8", Color(0xFFF2B179))
        Espacio()
        Cuadro("2", Color(0xFFEEE4DA))
        Espacio()
        Cuadro("4", Color(0xFFEDE0C8))
    }
}

/* ---------- CUADRO ---------- */

@Composable
fun Cuadro(texto: String, color: Color) {

    Box(
        modifier = Modifier
            .size(64.dp)
            .background(color, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = texto,
            fontSize = 20.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun Espacio() {
    Spacer(modifier = Modifier.width(12.dp))
}


@Composable
fun Botones() {

    Row {

        Box(
            modifier = Modifier
                .width(140.dp)
                .height(52.dp)
                .background(Color(0xFF9E8F80), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Play Again",
                fontSize = 16.sp,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Box(
            modifier = Modifier
                .width(100.dp)
                .height(52.dp)
                .background(Color(0xFFE0DDD6), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Undo",
                fontSize = 16.sp,
                color = Color(0xFFB5AEA4)
            )
        }
    }
}



