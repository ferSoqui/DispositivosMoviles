package com.example.moviles.componentes

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Minimize
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moviles.componentes.matematicas.NumberTextFill

@Preview(showBackground = true) // Permite ver este composable en la vista previa
@Composable // Indica que esta función construye interfaz gráfica
fun CajasTexto(){

    // Variable de estado que guarda el primer número ingresado
    // remember mantiene el valor mientras el composable esté activo
    // mutableStateOf hace que la UI se actualice cuando cambie el valor
    var number by remember { mutableStateOf("") }

    // Variable de estado para el segundo número
    var number2 by remember { mutableStateOf("") }

    // Variable de estado para mostrar el resultado
    var result by remember { mutableStateOf("") }

    // Column organiza los elementos verticalmente
    Column(
        modifier = Modifier
            .fillMaxSize() // Ocupa todo el tamaño de la pantalla
            .padding(16.dp), // Agrega espacio interno de 16dp
        verticalArrangement = Arrangement.Center // Centra el contenido verticalmente
    ) {

        // Row organiza los elementos horizontalmente
        Row(modifier = Modifier.fillMaxWidth()) {

            // Campo personalizado para ingresar el primer número
            // weight(2f) hace que ocupe más espacio proporcional
            NumberTextFill(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(2f)
            ){
                // Cada vez que el usuario escribe, se actualiza number
                number = it
            }

            // Espacio flexible entre los dos campos
            Spacer(modifier = Modifier.fillMaxWidth().weight(1f))

            // Segundo campo para ingresar el segundo número
            NumberTextFill(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(2f)
            ){
                number2 = it
            }
        }

        // Espacio vertical entre secciones
        Spacer(modifier = Modifier.height(16.dp))

        // Fila donde están los botones principales
        Row(
            verticalAlignment = Alignment.CenterVertically, // Centra verticalmente
            horizontalArrangement = Arrangement.Center, // Centra horizontalmente
            modifier = Modifier.fillMaxWidth()
        ) {

            // Botón de restar (aún no tiene funcionalidad)
            OutlinedButton(onClick = {}) {
                Text("Restar")
            }

            Spacer(modifier = Modifier.width(8.dp)) // Espacio horizontal

            // Texto que funciona como botón para borrar todo
            Text(
                "Borrar todo",
                modifier = Modifier.clickable(
                    onClick = {
                        // Limpia los valores y el resultado
                        result = ""
                        number = ""
                        number2 = ""
                    }
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Botón con icono para sumar
            IconButton(onClick = {

                // Verifica que ambos textos puedan convertirse a número entero
                if(number.toIntOrNull() != null && number2.toIntOrNull() != null){

                    // Convierte a entero, suma y convierte el resultado a texto
                    result = (number.toInt() + number2.toInt()).toString()

                }else{
                    // Si no son números válidos muestra mensaje de error
                    result = "Favor ingresa solo numeros"
                }

            }) {

                // Icono de suma (+)
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "sumar"
                )
            }
        }

        // Segunda fila con más botones
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {

            // Botón Multiplicar (sin lógica aún)
            Button(onClick = {}) {
                Text("Multiplicar")
            }

            // Botón Dividir (sin lógica aún)
            TextButton(onClick = {}) {
                Text("Dividir")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Muestra el resultado debajo de los botones
        Text(result)
    }
}

