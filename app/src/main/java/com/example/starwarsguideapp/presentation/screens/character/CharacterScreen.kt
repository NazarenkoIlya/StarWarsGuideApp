package com.example.starwarsguideapp.presentation.screens.character

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.starwarsguideapp.R
import com.example.starwarsguideapp.common.model.InfoItem
import com.example.starwarsguideapp.common.model.ScreenState
import com.example.starwarsguideapp.presentation.MainContent
import com.example.starwarsguideapp.presentation.components.BasicInformationComponent
import com.example.starwarsguideapp.presentation.components.BasicInformationItemCard
import com.example.starwarsguideapp.presentation.components.CharacterListItemCard
import com.example.starwarsguideapp.presentation.components.ErrorInformationComponent
import com.example.starwarsguideapp.presentation.components.FilmsListItem
import com.example.starwarsguideapp.presentation.components.SpeciesListItem
import com.example.starwarsguideapp.presentation.components.TitleComponent
import com.example.starwarsguideapp.presentation.screens.character.state.CharacterDetailItem
import com.example.starwarsguideapp.presentation.screens.character.state.CharacterUIState
import com.example.starwarsguideapp.presentation.screens.characterlist.CharacterListViewModel
import com.example.starwarsguideapp.presentation.screens.characterlist.state.CharacterListUIState
import com.example.starwarsguideapp.presentation.ui.theme.StarWarsGuideAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterScreen(
    onBackClick: () -> Unit,
    id: Int,
    name: String,
) {


    val viewModel: CharacterViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.loadData(id)
    }


    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                title = {
                    Text(
                        text = name,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                },
                actions = {
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    scrolledContainerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
            )
        },
        content = { innerPadding ->

            CharacterView(
                state = state,
                modifier = Modifier.padding(innerPadding)
            )

        }
    )
}

@Composable
fun CharacterView(
    modifier: Modifier = Modifier,
    state: CharacterUIState = CharacterUIState(state = ScreenState.Success),
) {
    Box(
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        when (state.state) {
            is ScreenState.Error -> ErrorInformationComponent(
                errorText = state.state.message
            )

            ScreenState.Loading -> CircularProgressIndicator(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(50.dp)
            )

            ScreenState.Success -> {

                LazyColumn {
                    items(
                        items = state.items
                    )
                    { item ->
                        when (item) {
                            is CharacterDetailItem.BasicInfo -> {

                                BasicInformationItemCard(
                                    InfoItem(
                                        label = stringResource(R.string.birth_year),
                                        value = item.birthYear
                                    )
                                )
                                BasicInformationItemCard(
                                    InfoItem(
                                        label = stringResource(R.string.height),
                                        value = item.height
                                    )
                                )
                                BasicInformationItemCard(
                                    InfoItem(
                                        label = stringResource(R.string.mass),
                                        value = item.mass
                                    )
                                )
                                BasicInformationItemCard(
                                    InfoItem(
                                        label = stringResource(R.string.gender),
                                        value = item.gender
                                    )
                                )

                            }

                            is CharacterDetailItem.Film -> {
                                FilmsListItem(
                                    filmInfo = item
                                )
                            }

                            is CharacterDetailItem.SectionError -> {
                                ErrorInformationComponent(item.message)
                            }

                            is CharacterDetailItem.SectionHeader -> {
                                TitleComponent(item.title)
                            }

                            is CharacterDetailItem.Species -> {

                                SpeciesListItem(
                                    speciesInfo = item,
                                )
                            }
                        }
                    }
                }

            }
        }

    }
}

@Composable
@Preview(showBackground = true)
fun CharacterPreview() {
    CharacterView()
}
