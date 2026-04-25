package com.example.moviles.listas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviles.R
import kotlinx.coroutines.flow.Flow


@Preview (showBackground = true)
@Composable
fun ProductPreview(){
    val computador = ProductModel(R.drawable.cake, "Amuseables Sports Tennis Ball", "€30.00")
    ProductoView(producto = computador){

    }

}


@Composable
fun ProductoView(producto: ProductModel, selected: () -> Unit){
    var agregado by remember { mutableStateOf(value = false) }
    var resultado by remember { mutableStateOf(value = "") }

    fun addCart (){
        agregado = !agregado
        if (agregado){
            resultado = "Agregaste ${producto.nombre} al carrito"
        } else {
            resultado = ""
        }
    }

    Card(modifier = Modifier.fillMaxWidth().padding(all = 10.dp), colors = CardDefaults.cardColors(containerColor = Color(
        0xFFF4F4F5
    )
    )){
        Column(modifier = Modifier.fillMaxWidth()) {
        Row() {
            Image(painter = painterResource(id = producto.imagen),
                contentDescription = "Imagen de producto",
                modifier = Modifier.size(size = 120.dp))

            Column() {
                Text(producto.nombre,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF83605F))

                Spacer(modifier = Modifier.height(5.dp))
                Text(text = "Out of Stock",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.Gray)

                Spacer(modifier = Modifier.height(5.dp))
                Text(text = "★★★★★ (52 Reviews)",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Light,
                    color = Color(0xFF3A2C2C)
                )

                Spacer(modifier = Modifier.height(5.dp))
                Text(text = producto.precio,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Light,
                    color = Color(0xFF050202))

                Spacer(modifier = Modifier.height(5.dp))
                Button (onClick = {addCart()
                                  selected()}, colors = ButtonDefaults.buttonColors(

                    containerColor = Color(0xFF725E58
                )
                )) {
                    Icon( imageVector = Icons.Default.AddShoppingCart, contentDescription = "")
                    Text("   Agregar al Carrito",
                        color = Color(0xFFFFFFFF,)

                    )
                    Spacer(modifier = Modifier.height(20.dp))
                }


            }
        }



    }}
}