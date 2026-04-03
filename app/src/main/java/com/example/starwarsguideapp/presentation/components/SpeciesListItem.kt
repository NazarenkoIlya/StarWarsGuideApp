package com.example.starwarsguideapp.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.starwarsguideapp.presentation.screens.character.state.CharacterDetailItem.Species


@Composable
fun SpeciesListItem(
    speciesInfo: Species = Species(0, "Человек", "Описание 1", "Описание 2")
) {
    Card(
        modifier = Modifier
            .padding(horizontal = 2.dp, vertical = 5.dp)
            .fillMaxWidth(),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp,
            pressedElevation = 8.dp
        ),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Color.Gray)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
        ) {
            Text(
                speciesInfo.name,
                fontSize = 20.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.padding(vertical = 1.dp))
            Text(speciesInfo.classification, fontSize = 15.sp, color = Color.Black)
            Spacer(modifier = Modifier.padding(vertical = 1.dp))
            Text(speciesInfo.designation, fontSize = 15.sp, color = Color.Black)
        }
    }
}

@Composable
@Preview(showBackground = true)
fun SpeciesListItemPreview() {
    SpeciesListItem()
}