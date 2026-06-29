package com.mohamed.azkorallah.data.data_sources.local.dataStore.keys

import androidx.datastore.preferences.core.booleanPreferencesKey

object FirstLaunchPrefs {
    val FIRST_LAUNCH = booleanPreferencesKey("first_launch")
}