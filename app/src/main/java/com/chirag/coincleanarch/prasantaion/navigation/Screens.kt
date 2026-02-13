package com.chirag.coincleanarch.prasantaion.navigation

sealed class Screens(val route: String) {

    object CharacterScreen : Screens("character_screen")

    object CharacterPagingScreen : Screens("character_pagination_screen")

//    object CharacterItem : Screens("character_item_screen")

    object CharacterDetailScreen :
        Screens("character_detail_screen/{characterId}") {

        fun createRoute(characterId: String): String {
            return "character_detail_screen/$characterId"
        }
    }

//    object CharacterDetailsScreen :
//        Screens("character_details_screen/{characterId}") {
//
//        fun passCharacterId(characterId: Int): String {
//            return "character_details_screen/$characterId"
//        }
//    }

}