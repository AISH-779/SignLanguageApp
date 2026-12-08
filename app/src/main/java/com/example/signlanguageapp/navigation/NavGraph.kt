package com.example.signlanguageapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.signlanguageapp.screens.*

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "language_selection"
    ) {

        // LANGUAGE SELECTION

        composable("language_selection") {
            LanguageSelectionScreen(navController)
        }

        // ENGLISH HOME

        composable("english_home") {
            EnglishHomeScreen(navController)
        }

        // KANNADA HOME

        composable("kannada_home") {
            KannadaHomeScreen(navController)
        }

        // ENGLISH ALPHABETS GRID

        composable("alphabet_grid") {
            AlphabetGridScreen(navController)
        }

        // ENGLISH ALPHABET DETAIL

        composable(
            route = "alphabet_detail/{letter}/{imageRes}",

            arguments = listOf(

                navArgument("letter") {
                    type = NavType.StringType
                },

                navArgument("imageRes") {
                    type = NavType.IntType
                }
            )

        ) { backStackEntry ->

            val letter =
                backStackEntry.arguments?.getString("letter") ?: "A"

            val imageRes =
                backStackEntry.arguments?.getInt("imageRes") ?: 0

            AlphabetDetailScreen(
                navController = navController,
                letter = letter,
                imageRes = imageRes
            )
        }

        // ENGLISH NUMBERS GRID

        composable("numbers_grid") {
            NumbersGridScreen(navController)
        }

        // ENGLISH NUMBER DETAIL

        composable(
            route = "number_detail/{number}",
            arguments = listOf(
                navArgument("number") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val number =
                backStackEntry.arguments?.getString("number") ?: "1"

            NumberDetailScreen(
                navController = navController,
                number = number
            )
        }

        // KANNADA VYANJANAGALU

        composable("vyanjanagalu") {
            VyanjanagaluScreen(navController)
        }

        // KANNADA VYANJANA DETAIL

        composable(
            route = "vyanjana_detail/{letter}/{imageRes}",

            arguments = listOf(

                navArgument("letter") {
                    type = NavType.StringType
                },

                navArgument("imageRes") {
                    type = NavType.IntType
                }
            )

        ) { backStackEntry ->

            val letter =
                backStackEntry.arguments?.getString("letter") ?: ""

            val imageRes =
                backStackEntry.arguments?.getInt("imageRes") ?: 0

            KannadaVyanjanaDetailScreen(
                navController = navController,
                letter = letter,
                imageRes = imageRes
            )
        }

        // KANNADA SWARAGALU

        composable("swaragalu") {
            SwaragaluScreen(navController)
        }

        // KANNADA NUMBERS

        composable("kannada_numbers") {
            KannadaNumbersScreen(navController)
        }

        // KANNADA NUMBER DETAIL

        composable(
            route = "kannada_number_detail/{title}/{imageRes}",

            arguments = listOf(

                navArgument("title") {
                    type = NavType.StringType
                },

                navArgument("imageRes") {
                    type = NavType.IntType
                }
            )

        ) { backStackEntry ->

            val title =
                backStackEntry.arguments?.getString("title") ?: ""

            val imageRes =
                backStackEntry.arguments?.getInt("imageRes") ?: 0

            KannadaNumberDetailScreen(
                navController = navController,
                title = title,
                imageRes = imageRes
            )
        }

        // BASIC WORD GROUPS



        composable(
            route = "basic_word_groups/{language}",

            arguments = listOf(
                navArgument("language") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val language =
                backStackEntry.arguments?.getString("language") ?: "english"

            BasicWordGroupsScreen(
                navController = navController,
                language = language
            )
        }

        // WORD LIST SCREEN

        composable(
            route = "word_list/{groupName}/{language}",

            arguments = listOf(

                navArgument("groupName") {
                    type = NavType.StringType
                },

                navArgument("language") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val groupName =
                backStackEntry.arguments?.getString("groupName") ?: ""

            val language =
                backStackEntry.arguments?.getString("language")
                    ?: "english"

            WordListScreen(
                navController = navController,
                groupName = groupName,
                language = language
            )
        }

        // WORD VIDEO DETAIL

        composable(
            route = "word_video/{title}/{videoRes}",

            arguments = listOf(

                navArgument("title") {
                    type = NavType.StringType
                },

                navArgument("videoRes") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val title =
                backStackEntry.arguments?.getString("title") ?: ""

            val videoRes =
                backStackEntry.arguments?.getInt("videoRes") ?: 0

            WordVideoScreen(
                navController = navController,
                title = title,
                videoRes = videoRes
            )
        }

        // IMAGE DETAIL

        composable(
            route = "image_detail/{imageRes}/{title}",
            arguments = listOf(
                navArgument("imageRes") {
                    type = NavType.IntType
                },
                navArgument("title") {
                    type = NavType.StringType
                }
            )
        ) {

            val imageRes =
                it.arguments?.getInt("imageRes") ?: 0

            val title =
                it.arguments?.getString("title") ?: ""

            ImageDetailScreen(
                navController = navController,
                imageRes = imageRes,
                title = title
            )
        }

        // VIDEO PLAYER

        composable(
            route = "video_player/{videoId}",
            arguments = listOf(
                navArgument("videoId") {
                    type = NavType.IntType
                }
            )
        ) {

            val videoId =
                it.arguments?.getInt("videoId") ?: 0

            VideoPlayerScreen(
                navController = navController,
                videoResId = videoId
            )
        }
    }
}