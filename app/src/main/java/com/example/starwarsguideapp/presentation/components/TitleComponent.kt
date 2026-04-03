package com.example.starwarsguideapp.presentation.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Composable
fun TitleComponent(
    text: String = "Данные"
) {
    Text(
        text,
        fontSize = 20.sp,
        color = Color.Black,
        fontWeight = FontWeight.Bold
    )
}

@Composable
@Preview(showBackground = true)
fun TitleComponentPreview() {
    TitleComponent()
}