package com.chirag.coincleanarch.prasantaion.navigation

sealed class Screens(val route: String) {

    object CharacterScreen : Screens("character_screen")

//    object CharacterItem : Screens("character_item_screen")

    object CharacterDetailsScreen :
        Screens("character_details_screen/{characterId}") {

        fun passCharacterId(characterId: Int): String {
            return "character_details_screen/$characterId"
        }
    }

}