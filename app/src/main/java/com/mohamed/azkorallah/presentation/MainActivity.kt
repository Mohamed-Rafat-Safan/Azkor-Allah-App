package com.mohamed.azkorallah.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.mohamed.azkorallah.presentation.navigation.NavigationGraph
import com.mohamed.azkorallah.ui.theme.AzkorAllahTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //        // إعداد نافذة النظام
//        WindowCompat.setDecorFitsSystemWindows(window, false)
//
//        // جعل الأيقونات بيضاء
//        val controller = WindowInsetsControllerCompat(window, window.decorView)
//        controller.isAppearanceLightStatusBars = false // false = أيقونات بيضاء


        setContent {
            AzkorAllahTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    NavigationGraph()
                }
            }
        }
    }

}