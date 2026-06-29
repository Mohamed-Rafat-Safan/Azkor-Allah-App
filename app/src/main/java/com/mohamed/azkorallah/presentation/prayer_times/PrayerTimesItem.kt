package com.mohamed.azkorallah.presentation.prayer_times

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.WbTwilight
import androidx.compose.ui.graphics.vector.ImageVector
import com.batoulapps.adhan2.Prayer
import com.mohamed.azkorallah.utils.Converter.prayerNameArabic

data class PrayerTimesItem(
    val type: Prayer,
    val name: String,
    val time: String = "",
    val prayerIcon: ImageVector,
    val isCurrentPrayer: Boolean = false
)

val listPrayerTimes = listOf(
    PrayerTimesItem(
        type = Prayer.FAJR,
        name = prayerNameArabic(Prayer.FAJR),
        prayerIcon = Icons.Default.WbTwilight,
    ),
    PrayerTimesItem(
        type = Prayer.SUNRISE,
        name = prayerNameArabic(Prayer.SUNRISE),
        prayerIcon = Icons.Default.WbSunny,
        isCurrentPrayer = false
    ),
    PrayerTimesItem(
        type = Prayer.DHUHR,
        name = prayerNameArabic(Prayer.DHUHR),
        prayerIcon = Icons.Default.LightMode,
    ),
    PrayerTimesItem(
        type = Prayer.ASR,
        name = prayerNameArabic(Prayer.ASR),
        prayerIcon = Icons.Default.WbSunny,
    ),
    PrayerTimesItem(
        type = Prayer.MAGHRIB,
        name = prayerNameArabic(Prayer.MAGHRIB),
        prayerIcon = Icons.Default.NightsStay,
    ),
    PrayerTimesItem(
        type = Prayer.ISHA,
        name = prayerNameArabic(Prayer.ISHA),
        prayerIcon = Icons.Default.Bedtime,
    )
)
