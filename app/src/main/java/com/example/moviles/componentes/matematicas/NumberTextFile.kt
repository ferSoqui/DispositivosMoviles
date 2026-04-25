package com.example.moviles.componentes.matematicas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Composable
// Composable que crea un campo para ingresar solo números
// modificador: permite cambiar tamaño/estilo desde afuera
// fill: función que envía el número al componente padre
fun NumberTextFill(modifier: Modifier, fill: (String) -> Unit){

    // Guarda lo que el usuario escribe
    var number by remember { mutableStateOf("") }

    // Contenedor vertical con fondo verde
    Column(modifier = modifier.background(Color.Green)) {

        Text("Ingresa un numero ") // Texto guía

        TextField(
            value = number, // Muestra el valor actual
            onValueChange = { textoEscrito ->

                // Si lo escrito es número válido
                if(textoEscrito.toIntOrNull() != null){
                    number = textoEscrito
                    fill(number) // Envía el valor al padre
                } else {
                    number = "" // Si no es número, limpia
                }
            }
        )
    }
}

@Preview
@Composable
fun NumberTextFillPreview() {

    // Variable para mostrar el número recibido
    var texto by remember { mutableStateOf("") }

    Column {
        Text(texto) // Muestra el número escrito

        // Llama al composable y recibe el número
        NumberTextFill(modifier = Modifier.fillMaxWidth()) {
            texto = it
        }
    }
}

