package com.mohamed.azkorallah.data.data_sources.local.dataStore.keys

import androidx.datastore.preferences.core.booleanPreferencesKey

object PrayerPrefs {
    val FAJR = booleanPreferencesKey("fajr_notify")
    val SUNRISE = booleanPreferencesKey("sunrise_notify")
    val DHUHR = booleanPreferencesKey("dhuhr_notify")
    val ASR = booleanPreferencesKey("asr_notify")
    val MAGHRIB = booleanPreferencesKey("maghrib_notify")
    val ISHA = booleanPreferencesKey("isha_notify")
}