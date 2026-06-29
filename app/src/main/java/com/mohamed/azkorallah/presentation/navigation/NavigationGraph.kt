package com.mohamed.azkorallah.presentation.navigation

import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mohamed.azkorallah.presentation.azkar.AzkarContentScreen
import com.mohamed.azkorallah.presentation.azkar.AzkarScreen
import com.mohamed.azkorallah.presentation.home.HomeScreen
import com.mohamed.azkorallah.presentation.prayer_times.PrayerTimesScreen
import com.mohamed.azkorallah.presentation.qibla_direction.QiblaDirectionScreen
import com.mohamed.azkorallah.presentation.quran.main_quran.QuranScreen
import com.mohamed.azkorallah.presentation.quran.quran_content_images.QuranContentScreen
import com.mohamed.azkorallah.presentation.quran.quran_search.QuranSearchScreen
import com.mohamed.azkorallah.presentation.radio.RadioContentScreen
import com.mohamed.azkorallah.presentation.radio.RadioScreen
import com.mohamed.azkorallah.presentation.splash.SplashScreen
import com.mohamed.azkorallah.presentation.tasbih.TasbihAddEditScreen
import com.mohamed.azkorallah.presentation.tasbih.TasbihContentScreen
import com.mohamed.azkorallah.presentation.tasbih.TasbihScreen
import com.mohamed.azkorallah.utils.Screen
import com.google.accompanist.navigation.animation.AnimatedNavHost

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun NavigationGraph() {
    val navController = rememberNavController()

    AnimatedNavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        enterTransition = {
            slideInHorizontally { it } + fadeIn()
        },
        exitTransition = {
            slideOutHorizontally { -it / 2 } + fadeOut()
        },
        popEnterTransition = {
            slideInHorizontally { -it } + fadeIn()
        },
        popExitTransition = {
            slideOutHorizontally { it / 2 } + fadeOut()
        }
    ) {
        composable(route = Screen.Splash.route) {
            SplashScreen(navigateToHome = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Splash.route) {
                        inclusive = true
                    }
                }
            })
        }

        composable(route = Screen.Home.route) {
            HomeScreen(navigateTo = { screen ->
                if (screen == Screen.Quran) {
                    navController.navigate("${Screen.Quran.route}/0")
                } else if (screen == Screen.PrayerTimes) {
                    navController.navigate(Screen.PrayerTimes.route)
                } else if (screen == Screen.QiblaDirection) {
                    navController.navigate(Screen.QiblaDirection.route)
                } else if (screen == Screen.Azkar) {
                    navController.navigate(Screen.Azkar.route)
                } else if (screen == Screen.Tasbih) {
                    navController.navigate(Screen.Tasbih.route)
                } else if (screen == Screen.Radio) {
                    navController.navigate(Screen.Radio.route)
                }
            })
        }

        composable(
            route = "${Screen.Quran.route}/{tabIndex}",
            arguments = listOf(navArgument("tabIndex") { type = NavType.IntType })
        ) { backStackEntry ->

            val tabIndex = backStackEntry.arguments?.getInt("tabIndex") ?: 0

            QuranScreen(
                moveToSearch = {
                    navController.navigate(Screen.QuranSearch.route)
                }, moveToMark = { pageNum ->
                    navController.navigate("${Screen.QuranContent.route}/$pageNum")
                },
                moveToQuranContent = { pageNum ->
                    navController.navigate("${Screen.QuranContent.route}/$pageNum")
                },
                tabIndex = tabIndex
            )
        }

        composable(route = "${Screen.QuranContent.route}/{pageNum}") { backStackEntry ->
            val page = backStackEntry.arguments?.getString("pageNum")?.toInt() ?: 0

            QuranContentScreen(
                pageNum = page,
                moveToSearch = { navController.navigate(Screen.QuranSearch.route) },
                moveToQuranScreen = { index ->
                    navController.navigate("${Screen.Quran.route}/$index")
                },
                moveToMark = { pageNum ->
                    navController.navigate("${Screen.QuranContent.route}/$pageNum")
                }
            )
        }

        composable(route = Screen.QuranSearch.route) {
            QuranSearchScreen(
                onAyaClick = { pageNum ->
                    navController.navigate("${Screen.QuranContent.route}/$pageNum")
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(route = Screen.PrayerTimes.route) {
            PrayerTimesScreen()
        }

        composable(route = Screen.QiblaDirection.route) {
            QiblaDirectionScreen()
        }

        composable(route = Screen.Azkar.route) {
            AzkarScreen(
                onItemClick = { category ->
                    navController.navigate("${Screen.AzkarContent.route}/$category")
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(route = "${Screen.AzkarContent.route}/{category}") { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: ""

            AzkarContentScreen(
                category = category,
                onBackClick = { navController.popBackStack() }
            )
        }


        composable(route = Screen.Tasbih.route) {
            TasbihScreen(
                onBackClick = { navController.popBackStack() },
                onTasbihClicked = { tasbihId ->
                    navController.navigate("${Screen.TasbihContent.route}/$tasbihId")
                },
                onTasbihAddClicked = {
                    navController.navigate("${Screen.TasbihAddEdit.route}/0")
                },
                onTasbihEditClicked = { tasbihId ->
                    navController.navigate("${Screen.TasbihAddEdit.route}/$tasbihId")
                }
            )
        }


        composable(route = "${Screen.TasbihContent.route}/{tasbihId}") { backStackEntry ->
            val tasbihId = backStackEntry.arguments?.getString("tasbihId")?.toInt() ?: 0

            TasbihContentScreen(
                tasbihId = tasbihId,
                onBackClick = { navController.popBackStack() }
            )
        }


        composable(route = "${Screen.TasbihAddEdit.route}/{tasbihId}") { backStackEntry ->
            val tasbihId = backStackEntry.arguments?.getString("tasbihId")?.toInt() ?: 0

            TasbihAddEditScreen(
                tasbihId = tasbihId,
                isEditMode = tasbihId != 0,
                onBackClick = { navController.popBackStack() },
                onSaveClick = { navController.popBackStack() }
            )
        }


        composable(route = Screen.Radio.route) {
            RadioScreen(
                onItemClick = { radioId ->
                    navController.navigate("${Screen.RadioContent.route}/$radioId")
                },
                onBackClick = { navController.popBackStack() }
            )
        }


        composable(route = "${Screen.RadioContent.route}/{radioId}") { backStackEntry ->
            val radioId = backStackEntry.arguments?.getString("radioId")?.toInt() ?: 0

            RadioContentScreen(
                radioId = radioId,
                onBackClick = { navController.popBackStack() }
            )
        }

    }
}
