package com.chirag.coincleanarch.prasantaion.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.chirag.coincleanarch.prasantaion.state.CharacterState

@Composable
fun CharacterScreen(modifier: Modifier, characterState: CharacterState) {


    when {
        characterState.isLoading -> {
            Box(Modifier.fillMaxSize()) {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            }
        }

        !characterState.errorMsg.isNullOrEmpty() -> {
            Box(Modifier.fillMaxSize()) {
                Text(
                    text = characterState.errorMsg!!,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }

        !characterState.characters.isNullOrEmpty() -> {
            LazyColumn {
                items(characterState.characters!!) {
                    CharacterItem(modifier = Modifier, character = it)
                }
            }
        }
    }


}