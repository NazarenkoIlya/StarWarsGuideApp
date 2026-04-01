package com.example.starwarsguideapp.presentation.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.starwarsguideapp.presentation.screens.character.state.InfoItem

@Composable
fun BasicInformationComponent(
    vararg information: InfoItem
) {
    LazyColumn {
        items(
            items = information,
        )
        { info ->
            BasicInformationItemCard(info)
        }
    }
}

@Composable
@Preview(showBackground = true)
fun BasicInformationComponentPreview() {
    BasicInformationComponent()
}