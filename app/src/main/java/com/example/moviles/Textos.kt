package com.example.moviles


import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import java.awt.font.TextAttribute

@Preview(showBackground = true)
@Composable
fun MyTextView(){
    val myFontColor = Color.DarkGray
    val tamanioFuente = 50.sp


    Text(
        text = stringResource(R.string.hello_world),
        color = Color.Blue,
        fontSize = 80.sp,
        fontStyle = FontStyle.Italic,
        fontWeight = FontWeight.Light,
        fontFamily = FontFamily.Cursive,
        letterSpacing = 10.sp, // espacio entre lieas
        lineHeight = 77.sp, // espacio entre renglones
        textDecoration = TextDecoration.None,
        textAlign = TextAlign.Start,
        maxLines = 10,
        //minLines = 5,
        overflow = TextOverflow.Ellipsis,
    )

}
