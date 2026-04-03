package com.example.starwarsguideapp.presentation.screens.characterlist

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.starwarsguideapp.R
import com.example.starwarsguideapp.common.model.ScreenState
import com.example.starwarsguideapp.presentation.components.CharacterListItemCard
import com.example.starwarsguideapp.presentation.components.ErrorInformationComponent
import com.example.starwarsguideapp.presentation.screens.characterlist.state.CharacterListUIState
import kotlinx.coroutines.flow.distinctUntilChanged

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
                onLoadNext = viewModel::loadNextPage,
                onRetry = viewModel::loadFirstPage,
                onSearch = viewModel::searchCharacter,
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
    onLoadNext: () -> Unit = {},
    onRetry: () -> Unit = {},
    onSearch: (String) -> Unit = {},
    @SuppressLint("ModifierParameter") modifier: Modifier = Modifier
) {

    var search by rememberSaveable { mutableStateOf("") }
    Box(
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        when (state.state) {
            is ScreenState.Error -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    ErrorInformationComponent(state.state.message)

                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = onRetry) {
                        Text("Retry")
                    }
                }
            }

            ScreenState.Loading -> CircularProgressIndicator(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(50.dp)
            )

            ScreenState.Success -> {
                Column {
                    Box {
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

                        IconButton(
                            onClick = {
                                onSearch(search)
                            },
                            modifier = Modifier
                                .padding(bottom = 16.dp)
                                .align(Alignment.CenterEnd)
                        ) {
                            Icon(Icons.Default.Search, contentDescription = "search")
                        }
                    }


                    val listState = rememberLazyListState()

                    LaunchedEffect(listState) {
                        snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
                            .distinctUntilChanged()
                            .collect { lastVisibleIndex ->

                                Log.d("CCCCC", "CharacterListView: ${lastVisibleIndex}")
                                Log.d("CCCCC", "CharacterListView: ${state.characterList.size - 1}")
                                Log.d(
                                    "CCCCC",
                                    "CharacterListView: ${state.characterList.isNotEmpty()}"
                                )
                                Log.d(
                                    "CCCCC", "CharacterListView: ${
                                        lastVisibleIndex != null &&
                                                lastVisibleIndex >= state.characterList.size - 3 &&
                                                state.characterList.isNotEmpty()
                                    }"
                                )
                                if (lastVisibleIndex != null &&
                                    lastVisibleIndex >= state.characterList.size - 1 &&
                                    state.characterList.isNotEmpty()
                                ) {
                                    onLoadNext()
                                }
                            }
                    }

                    LazyColumn(state = listState)  {
                        items(
                            items = state.characterList,
                            key = { it.id },
                        )
                        { info ->
                            CharacterListItemCard(
                                infoItem = info,
                                navigateTo = navigateTo
                            )
                        }
                    }
                }
                if (state.isLoadingNewPage) {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .size(25.dp)
                    )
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

