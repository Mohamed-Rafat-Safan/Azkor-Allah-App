package com.mohamed.azkorallah.data.data_sources.local.dataStore


import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import com.mohamed.azkorallah.utils.Constant.DATASTORE_PRAYER_TIMES

val Context.dataStore by preferencesDataStore(
    name = DATASTORE_PRAYER_TIMES
)
