package com.example.moviles.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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

fun Cajas (){
Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center ){
    Box(modifier = Modifier.size(size = 240.dp)){

        Text(text = "1", modifier = Modifier.background(color = Color.Blue).align(Alignment.TopStart).padding(all = 12.dp), color = Color.White )
        Text(text = "2", modifier = Modifier.background(color = Color.Red).align(Alignment.TopCenter).padding(all = 12.dp), color = Color.White )
        Text(text = "3", modifier = Modifier.background(color = Color.Green).align(Alignment.TopEnd).padding(all = 12.dp), color = Color.Black )

        Text(text = "4", modifier = Modifier.background(color = Color.Cyan).align(Alignment.Center).padding(all = 12.dp), color = Color.Black )
        Text(text = "5", modifier = Modifier.background(color = Color.Yellow).align(Alignment.CenterStart).padding(all = 12.dp), color = Color.Black)
        Text(text = "6", modifier = Modifier.background(color = Color.Magenta).align(Alignment.CenterEnd).padding(all = 12.dp), color = Color.White)


        Text(text = "7", modifier = Modifier.background(color = Color.Green).align(Alignment.BottomStart).padding(all = 12.dp), color = Color.White)
        Text(text = "8", modifier = Modifier.background(color = Color.DarkGray).align(Alignment.BottomCenter).padding(all = 12.dp), color = Color.White)
        Text(text = "9", modifier = Modifier.background(color = Color.Gray).align(Alignment.BottomEnd).padding(all = 12.dp), color = Color.White)
    }
}


}



@Composable
fun Interna (texto: String, colorFondo: Color, colorTexto: Color = Color.Black){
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



