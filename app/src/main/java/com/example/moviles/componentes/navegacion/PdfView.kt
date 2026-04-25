package com.example.moviles.componentes.navegacion

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

//@Preview(showBackground = true)
@Composable
fun PdfView (generarReporte : ReportModel){
    Column(modifier = Modifier.fillMaxSize()) {
        Text("Nombre de la sección: ${generarReporte.nombreSeccion}")
        Text("Número de la sección: ${generarReporte.numeroSeccion}")
        Text("Nombre del Encargado: ${generarReporte.nombreEncargado}")
    }
}

@Preview(showBackground = true)
@Composable
fun PdfView(){
    val reporte = ReportModel(numeroSeccion = 1, nombreEncargado = "Juan", nombreSeccion = "pollo")
    PdfView(generarReporte = reporte)
}
