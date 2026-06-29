package com.mohamed.azkorallah.data.data_sources.local.dataStore.keys

import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object CurrentPayerPrefs {
    val PRAYER_NAME = stringPreferencesKey("prayer_name")
    val PRAYER_TIME = longPreferencesKey("prayer_time")
}
