package com.example.moviles.componentes

import android.R
import android.inputmethodservice.Keyboard
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moviles.MyTextView

//@Preview (showBackground = true)
@Composable
fun Columnas(){
    Column(
        verticalArrangement = Arrangement.Bottom ,
        modifier = Modifier.background(Color.Magenta).padding( end = 10.dp)
            .background(Color.Gray)
            .padding(end = 20.dp),


        horizontalAlignment = Alignment.End
        ) {
        MyTextView()
        Text( text = "holaa")
        Spacer( modifier = Modifier.height(8.dp))
        Text( text = "como estann")
        Spacer( modifier = Modifier.height(3.dp))
        Text( text = "hooy")
        Spacer( modifier = Modifier.height(6.dp))
    }
}

//@Preview (showBackground = true)
@Composable
fun Separadores(){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally


    ) {
        Text( text = "Maria" , modifier = Modifier.fillMaxSize().weight(weight = 0.25f) )
        HorizontalDivider(thickness = 10.dp, color = Color.Red )
        Text( text = "Fernanda", modifier = Modifier.fillMaxSize().weight( weight = 0.5f) )
        Text( text = "Velasco" , modifier = Modifier.fillMaxSize().weight( weight = 0.25f) )
        Columnas()

    }

}

@Preview(showBackground = true)
@Composable
fun Filas() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "Uno")
        VerticalDivider()

        Column {
            Text(text = "Dos")
            Text(text = "Cuatro")
            Text(text = "Cinco")
            Text(text = "Seis")
        }

        Column(Modifier.width(100.dp)) {
            Text(text = "Tres")
            Row {
                Box(
                    Modifier
                        .background(Color.Red)
                        .width(20.dp)
                        .height(20.dp)
                )
                Box(
                    Modifier
                        .background(Color.Blue)
                        .width(40.dp)
                        .height(40.dp)
                )
            }
        }
    }
}




