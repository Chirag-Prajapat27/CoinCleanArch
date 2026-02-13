package com.chirag.coincleanarch.prasantaion.components
import androidx.compose.foundation.lazy.LazyColumn
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import com.chirag.coincleanarch.prasantaion.viewmodel.CharactersViewModel

@Composable
fun CharacterPagingScreen(
    viewModel: CharactersViewModel = hiltViewModel()
) {

    val characters = viewModel.pagedCharacters
        .collectAsLazyPagingItems()

    LazyColumn {

        items( count = characters.itemCount) { index ->
            val character = characters[index]
            character?.let {
                Text(text = it.name)
            }
        }

        characters.apply {
            when {
                loadState.refresh is LoadState.Loading -> {
                    item { CircularProgressIndicator() }
                }

                loadState.append is LoadState.Loading -> {
                    item { CircularProgressIndicator() }
                }

                loadState.refresh is LoadState.Error -> {
                    val error = loadState.refresh as LoadState.Error
                    item {
                        Text("Error: ${error.error.message}")
                    }
                }
            }
        }
    }
}
