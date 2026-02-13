package com.chirag.coincleanarch.prasantaion.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.CachePolicy
import coil.request.ImageRequest
import com.chirag.coincleanarch.domain.model.Characters
import com.chirag.coincleanarch.prasantaion.viewmodel.CharacterDetailViewModel

import com.chirag.coincleanarch.prasantaion.viewmodel.CharactersViewModel

@Composable
fun CharacterDetailsScreen(characterId: String,
                           viewModel: CharacterDetailViewModel  = hiltViewModel()) {
    val state = viewModel.state.collectAsState()

    state.value.character?.let { character ->

        CharacterDetailScreen(
            modifier = Modifier,
            character = character
        )
    }

}

@Composable
fun CharacterDetailScreen(modifier: Modifier, character: Characters) {

    Column(modifier = modifier
        .fillMaxWidth()
        .padding(20.dp)) {

        Card(elevation = CardDefaults.cardElevation(8.dp), shape = RoundedCornerShape(8.dp)) {

            Column(
                modifier = modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(character.image)
                        .crossfade(true)
                        .diskCachePolicy(CachePolicy.ENABLED)
                        .memoryCachePolicy(CachePolicy.ENABLED)
                        .networkCachePolicy(CachePolicy.ENABLED)
                        .build(),
                    contentDescription = "",
                    modifier = modifier.padding(16.dp).fillMaxWidth().clip(RectangleShape),
                    contentScale = ContentScale.Crop
                )
                Text(text = character.actor, fontWeight = FontWeight.Bold)
                Text(text = character.name)
                Spacer(modifier = modifier.padding(4.dp))
            }
        }
    }
}