package com.example.starwarsguideapp.presentation.components

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import com.example.starwarsguideapp.presentation.navigation.Screen
import com.example.starwarsguideapp.presentation.screens.characterlist.state.CharacterInfoItem


@Composable
fun CharacterListItemCard(
    infoItem: CharacterInfoItem = CharacterInfoItem(),
    navigateTo: (String) -> Unit = {}
) {

    Card(
        modifier = Modifier
            .padding(horizontal = 2.dp, vertical = 5.dp)
            .fillMaxWidth()
            .clickable {
                navigateTo(
                    Screen.Character.createRoute(
                        id = infoItem.id,
                        name = infoItem.name
                    )
                )
            },

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp,
            pressedElevation = 8.dp
        ),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Color.Gray)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
        ) {
            Text(infoItem.name, fontSize = 20.sp, color = Color.Blue, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.padding(vertical = 1.dp))
            Text(infoItem.info, fontSize = 14.sp, color = Color.Black)
        }
    }
}

@Composable
@Preview(showBackground = true)
fun CharacterListItemPreview() {
    CharacterListItemCard()
}