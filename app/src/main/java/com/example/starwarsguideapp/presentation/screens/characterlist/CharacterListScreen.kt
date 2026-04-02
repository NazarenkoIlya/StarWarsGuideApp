package com.example.starwarsguideapp.presentation.screens.characterlist

import android.annotation.SuppressLint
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.starwarsguideapp.R
import com.example.starwarsguideapp.common.model.ScreenState
import com.example.starwarsguideapp.presentation.components.BasicInformationItemCard
import com.example.starwarsguideapp.presentation.components.CharacterListItemCard
import com.example.starwarsguideapp.presentation.components.ErrorInformationComponent
import com.example.starwarsguideapp.presentation.screens.character.CharacterView
import com.example.starwarsguideapp.presentation.screens.characterlist.state.CharacterListUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterListScreen(
    navigateTo: (String) -> Unit
) {


    val viewModel: CharacterListViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.characters),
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

            CharacterListView(
                state = state,
                navigateTo = navigateTo,
                modifier = Modifier.padding(innerPadding)
            )
        }
    )
}


@Composable
fun CharacterListView(
    state: CharacterListUIState = CharacterListUIState(state = ScreenState.Success),
    navigateTo: (String) -> Unit = {},
    @SuppressLint("ModifierParameter") modifier: Modifier = Modifier
) {

    var search by rememberSaveable { mutableStateOf("") }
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
                Column {
                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                            .background(
                                Color.Transparent,
                                shape = RoundedCornerShape(16.dp)
                            ),
                        shape = RoundedCornerShape(16.dp),
                        placeholder = {
                            Text(stringResource(R.string.search_characters))
                        },
                    )
                    LazyColumn {
                        items(
                            items = state.characterList,
                        )
                        { info ->
                            CharacterListItemCard(
                                infoItem = info,
                                navigateTo = navigateTo
                            )
                        }
                    }

                }
            }
        }

    }
}

@Composable
@Preview(showBackground = true)
fun CharacterListPreview() {
    CharacterListView()
}

