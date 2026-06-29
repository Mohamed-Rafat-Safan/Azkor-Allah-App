package com.mohamed.azkorallah.utils

sealed class Screen(val route: String) {
    object Splash : Screen(route = "splash_screen")
    object Home : Screen(route = "home_screen")
    object Quran : Screen(route = "quran_screen")
    object QuranContent : Screen(route = "quran_content_screen")
    object QuranSearch : Screen(route = "quran_search_screen")

    object PrayerTimes : Screen(route = "prayer_times_screen")
    object QiblaDirection : Screen(route = "qibla_screen")

    object Azkar : Screen(route = "azkar_screen")
    object AzkarContent : Screen(route = "azkar_content_screen")

    object Tasbih : Screen(route = "tasbih_screen")
    object TasbihContent : Screen(route = "tasbih_content_screen")
    object TasbihAddEdit : Screen(route = "tasbih_add_edit_screen")

    object Radio : Screen(route = "radio_screen")
    object RadioContent : Screen(route = "radio_content_screen")


//    object PrayerTimesDetails : Screen(route = "prayer_times_details_screen")
//    object QuranDetails : Screen(route = "quran_details_screen")

}