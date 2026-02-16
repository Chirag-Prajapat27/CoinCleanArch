package com.chirag.coincleanarch.prasantaion.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.chirag.coincleanarch.prasantaion.navigation.Screens
import com.chirag.coincleanarch.prasantaion.state.CharacterState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterScreen(modifier: Modifier, characterState: CharacterState, navController: NavController) {

    Scaffold(modifier = modifier,
        topBar = {
            TopAppBar(title = { Text("Characters") })
        }
    ) { innerPadding ->

        when {
            characterState.isLoading -> {
                Box(Modifier
                    .fillMaxSize()
                    .padding(innerPadding)) {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                }
            }

            !characterState.errorMsg.isNullOrEmpty() -> {
                Box(Modifier
                    .fillMaxSize()
                    .padding(innerPadding)) {
                    Text(
                        text = characterState.errorMsg,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }

            !characterState.characters.isNullOrEmpty() -> {
                LazyColumn(modifier = Modifier.padding(innerPadding)) {
                    items(characterState.characters) {
                        CharacterItem(modifier = Modifier.clickable {
//                        CharacterItemPreview(modifier, character = it)
//                        navController.navigate(Screens.CharacterPagingScreen.route)
//                        navController.navigate(Screens.CharacterDetailScreen.createRoute(it.id)) ///Details Screen

                            navController.navigate(
                                Screens.CharacterDetailScreen.createRoute(it.id)
                            )

                        }, character = it)
                    }
                }
            }
        }
    }

}