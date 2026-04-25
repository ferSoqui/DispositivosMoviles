package com.example.moviles.listas

import android.util.Log
import android.widget.ListView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moviles.R
import kotlin.time.Duration.Companion.days


@Preview (showBackground = true)
@Composable

fun ListView(){
    val productVm = ProductViewModel ()
    var estado by remember {
        mutableStateOf(value = 0)
    }

    fun cambiodeColor(): Color {
        return if (estado == 0) Color.Black else Color.Blue

    }
    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(modifier = Modifier.background(color = cambiodeColor()).padding(all = 20.dp)) {
            item {
                Text(text = "hola")
            }
            items (productVm.getProducts()){ producto ->
                ProductoView(producto, selected = {
                    Log.d("EVENTO", "Probando el evento del producto")
                    estado = 1
                })
            }
            item { Text(text = "adios") }
        }

    }
}