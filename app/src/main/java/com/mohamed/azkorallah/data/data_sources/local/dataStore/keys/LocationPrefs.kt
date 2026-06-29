package com.mohamed.azkorallah.data.data_sources.local.dataStore.keys

import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object LocationPrefs {
    val LATITUDE = doublePreferencesKey("latitude")
    val LONGITUDE = doublePreferencesKey("longitude")

    val CITY = stringPreferencesKey("city")
    val GOVERNORATE = stringPreferencesKey("governorate")
    val COUNTRY = stringPreferencesKey("country")
}
