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

private val tileSize = 64.dp
private val tileSpacing = 12.dp
private val boardSize = 316.dp

@Preview(showBackground = true)
@Composable
fun GameOverScreen() {
    Column(
        modifier = Modifier
            .background(Color(0xFFFAF8EF))
            .padding(top = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Game Over",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF776E65)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "7000 points scored in 476 moves. 2 powerups used:",
            fontSize = 14.sp,
            color = Color(0xFF776E65)
        )

        Spacer(modifier = Modifier.height(24.dp))


        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Board()
        }

        Spacer(modifier = Modifier.height(24.dp))

        ActionButtons()
    }
}



@Composable
fun Board() {
    Box(
        modifier = Modifier
            .size(boardSize)
            .background(Color(0xFFBBADA0), RoundedCornerShape(16.dp))
            .padding(tileSpacing)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(tileSpacing)
        ) {
            RowTiles("2", "32", "2", "4")
            RowTiles("4", "64", "4", "128")
            RowTiles("8", "256", "512", "8")
            RowTiles("4", "8", "2", "4")
        }
    }
}

@Composable
fun RowTiles(a: String, b: String, c: String, d: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(tileSpacing)
    ) {
        Tile(a)
        Tile(b)
        Tile(c)
        Tile(d)
    }
}



@Composable
fun Tile(value: String) {

    val background = when (value) {
        "2" -> Color(0xFFEEE4DA)
        "4" -> Color(0xFFEDE0C8)
        "8" -> Color(0xFFF2B179)
        "32" -> Color(0xFFF67C5F)
        "64" -> Color(0xFFF65E3B)
        "128", "256", "512" -> Color(0xFFEDCF72)
        else -> Color(0xFFCDC1B4)
    }

    val textColor =
        if (value == "2" || value == "4") Color(0xFF776E65) else Color.White

    Box(
        modifier = Modifier
            .size(tileSize)
            .background(background, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = value,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
    }
}



@Composable
fun ActionButtons() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ButtonBox("Play Again", true)
        ButtonBox("Undo", false)
    }
}

@Composable
fun ButtonBox(text: String, active: Boolean) {

    val bg = if (active) Color(0xFF9E8F80) else Color(0xFFF7F6F2)
    val txt = if (active) Color.White else Color(0xFFB5AEA4)

    Box(
        modifier = Modifier
            .width(150.dp)
            .height(52.dp)
            .background(bg, RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = txt
        )
    }
}


