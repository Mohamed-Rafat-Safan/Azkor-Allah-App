package com.mohamed.azkorallah.presentation.common.navigation_drawer

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.mohamed.azkorallah.R

// Create Navigation Items Class to Select Unselect items
data class NavigationItems(
    @StringRes val titleResId: Int,
    @DrawableRes val iconResId: Int,
    val badgeCount: Int? = null,
)


///List of Navigation Items that will be clicked
val itemsNavigationDrawer = listOf(
    NavigationItems(
        titleResId = R.string.moveToMark,
        iconResId = R.drawable.bookmark_filled,
    ),
    NavigationItems(
        titleResId = R.string.surah,
        iconResId = R.drawable.surah,
        badgeCount = 114,
    ),
    NavigationItems(
        titleResId = R.string.juza,
        iconResId = R.drawable.juz,
        badgeCount = 30,
    ),
    NavigationItems(
        titleResId = R.string.pages,
        iconResId = R.drawable.pages,
        badgeCount = 604,
    ),
    NavigationItems(
        titleResId = R.string.doaa_alkhatm,
        iconResId = R.drawable.khetm_doaa,
    )
)