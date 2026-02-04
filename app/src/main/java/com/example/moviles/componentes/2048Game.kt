package com.example.moviles.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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

//@Preview(showBackground = true)
@Composable
fun Pantalla2048() {

    Column(
        modifier = Modifier
            .background(Color(0xFFFAF8EF))
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {



        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("☰", fontSize = 28.sp, color = Color(0xFF776E65))
            Text(
                "2048",
                fontSize = 48.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF776E65)
            )
            Text("⟳", fontSize = 28.sp, color = Color(0xFF776E65))
        }

        Spacer(modifier = Modifier.height(20.dp))



        Row(modifier = Modifier.fillMaxWidth()) {

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp)
                    .background(Color(0xFFEDEBE1), RoundedCornerShape(16.dp))
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("SCORE", fontSize = 14.sp, color = Color(0xFF776E65), fontWeight = FontWeight.ExtraBold,)
                    Text("1692", fontSize = 18.sp, color = Color(0xFF776E65), fontWeight = FontWeight.ExtraBold,)
                }
            }

            Spacer(modifier = Modifier.width(20.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp)
                    .background(Color(0xFFF7F6F2), RoundedCornerShape(16.dp))
                    .border(
                        width = 2.dp,
                        color = Color(0xFFE0DDD6),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("BEST", fontSize = 14.sp, color = Color(0xFF776E65), fontWeight = FontWeight.ExtraBold,)
                    Text("7000", fontSize = 18.sp, color = Color(0xFF776E65), fontWeight = FontWeight.ExtraBold,)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))



        Box(
            modifier = Modifier
                .size(320.dp)
                .background(Color(0xFFBBADA0), RoundedCornerShape(16.dp))
                .padding(8.dp)
        ) {

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CajaInterna("4", Color(0xFFEDE0C8), Color(0xFF776E65))
                    CajaInterna("32", Color(0xFFF67C5F))
                    CajaInterna("8", Color(0xFFF2B179))
                    CajaInterna("32", Color(0xFFF67C5F))
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CajaInterna("", Color(0xFFCDC1B4))
                    CajaInterna("16", Color(0xFFF59563))
                    CajaInterna("64", Color(0xFFF65E3B))
                    CajaInterna("4", Color(0xFFEDE0C8), Color(0xFF776E65))
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CajaInterna("", Color(0xFFCDC1B4))
                    CajaInterna("2", Color(0xFFEEE4DA), Color(0xFF776E65))
                    CajaInterna("128", Color(0xFFEDCF72))
                    CajaInterna("64", Color(0xFFF65E3B))
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CajaInterna("", Color(0xFFCDC1B4))
                    CajaInterna("", Color(0xFFCDC1B4))
                    CajaInterna("8", Color(0xFFF2B179))
                    CajaInterna("", Color(0xFFCDC1B4))
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))



        Box(
            modifier = Modifier
                .background(Color(0xFFEDEBE1), RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                BotonInferior("↺")
                BotonInferior("↔")
                BotonInferior("▦")
            }
        }
    }
}


@Composable
fun CajaInterna(
    texto: String,
    colorFondo: Color,
    colorTexto: Color = Color.White
) {
    Box(
        modifier = Modifier
            .size(70.dp)
            .background(colorFondo, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = texto,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = colorTexto
        )
    }
}


@Composable
fun BotonInferior(simbolo: String) {

    Box(
        modifier = Modifier
            .size(60.dp)
            .background(Color(0xFFBBADA0), RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = simbolo, fontSize = 24.sp, color = Color.White)
    }
}


///////////////////
@Preview(showBackground = true)
@Composable




