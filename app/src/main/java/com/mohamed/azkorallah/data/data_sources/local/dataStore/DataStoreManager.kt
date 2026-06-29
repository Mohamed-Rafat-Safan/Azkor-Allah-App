package com.mohamed.azkorallah.data.data_sources.local.dataStore

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import com.mohamed.azkorallah.data.data_sources.local.dataStore.keys.LocationPrefs
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DataStoreManager @Inject constructor(
    private val context: Context,
) {
    // ---------------------------- Prayer Times ----------------------------

    suspend fun saveNotification(
        prayer: Preferences.Key<Boolean>,
        enabled: Boolean
    ) {
        context.dataStore.edit { prefs ->
            prefs[prayer] = enabled
        }
    }

    fun getNotification(
        prayer: Preferences.Key<Boolean>
    ): Flow<Boolean> {
        return context.dataStore.data
            .map { it[prayer] ?: false }
    }


    // ---------------------------- Location ----------------------------

    suspend fun saveLocation(
        lat: Double,
        lng: Double,
        city: String?,
        governorate: String?,
        country: String?
    ) {
        context.dataStore.edit { prefs ->
            prefs[LocationPrefs.LATITUDE] = lat
            prefs[LocationPrefs.LONGITUDE] = lng
            prefs[LocationPrefs.CITY] = city ?: ""
            prefs[LocationPrefs.GOVERNORATE] = governorate ?: "القاهرة"
            prefs[LocationPrefs.COUNTRY] = country ?: "مصر"
        }
    }

    fun getLocation(): Flow<Pair<Double?, Double?>> {
        return context.dataStore.data.map { prefs ->
            val lat = prefs[LocationPrefs.LATITUDE]
            val lng = prefs[LocationPrefs.LONGITUDE]
            Pair(lat, lng)
        }
    }

    fun getLocationInfo(): Flow<Triple<String?, String?, String?>> {
        return context.dataStore.data.map { prefs ->
            val city = prefs[LocationPrefs.CITY]
            val governorate = prefs[LocationPrefs.GOVERNORATE]
            val country = prefs[LocationPrefs.COUNTRY]
            Triple(city, governorate, country)
        }
    }

}