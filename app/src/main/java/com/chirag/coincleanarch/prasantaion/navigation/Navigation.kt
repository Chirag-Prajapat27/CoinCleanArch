package com.chirag.coincleanarch.prasantaion.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.chirag.coincleanarch.prasantaion.components.CharacterDetailScreen
import com.chirag.coincleanarch.prasantaion.components.CharacterDetailsScreen
import com.chirag.coincleanarch.prasantaion.components.CharacterPagingScreen
import com.chirag.coincleanarch.prasantaion.components.CharacterScreen
import com.chirag.coincleanarch.prasantaion.viewmodel.CharactersViewModel

@Composable
fun Navigation() {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screens.CharacterScreen.route) {


        composable(Screens.CharacterScreen.route) {
            val charactersViewModel = hiltViewModel<CharactersViewModel>()

            val characterState = charactersViewModel.characterState.collectAsStateWithLifecycle().value
            CharacterScreen(modifier = Modifier, characterState = characterState, navController = navController)
        }

        composable(Screens.CharacterPagingScreen.route) {
            CharacterPagingScreen(modifier = Modifier)
        }

        composable(
            route = Screens.CharacterDetailScreen.route,
            arguments = listOf(
                navArgument("characterId") {
                    type = NavType.StringType
                }
            )
        ) {
            CharacterDetailScreen(navController = navController)
        }

//        composable(
//            route = Screens.CharacterDetailsScreen.route,
//            arguments = listOf(
//                navArgument("characterId") { type = NavType.IntType }
//            )
//        ) {
//            CharacterItem()
//        }

    }
}