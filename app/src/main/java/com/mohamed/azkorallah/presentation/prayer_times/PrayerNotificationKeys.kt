package com.mohamed.azkorallah.presentation.prayer_times

import androidx.datastore.preferences.core.Preferences
import com.batoulapps.adhan2.Prayer
import com.mohamed.azkorallah.data.data_sources.local.dataStore.keys.PrayerPrefs

object PrayerNotificationKeys {
    fun fromType(type: Prayer): Preferences.Key<Boolean> = when (type) {
        Prayer.FAJR -> PrayerPrefs.FAJR
        Prayer.DHUHR -> PrayerPrefs.DHUHR
        Prayer.ASR -> PrayerPrefs.ASR
        Prayer.MAGHRIB -> PrayerPrefs.MAGHRIB
        Prayer.ISHA -> PrayerPrefs.ISHA
        Prayer.SUNRISE -> PrayerPrefs.SUNRISE
        Prayer.NONE -> PrayerPrefs.FAJR
    }
}
