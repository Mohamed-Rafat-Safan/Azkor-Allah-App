package com.mohamed.azkorallah.presentation.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mohamed.azkorallah.data.data_sources.local.adhanLibrary.AdhanLibraryManager
import com.mohamed.azkorallah.data.data_sources.local.dataStore.DataStoreManager
import com.mohamed.azkorallah.data.data_sources.local.location.LocationManager
import com.mohamed.azkorallah.domain.model.prayer_times.LocationInfo
import com.mohamed.azkorallah.utils.LocationResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val locationManager: LocationManager,
    private val dataStoreManager: DataStoreManager,
    private val adhanLibraryManager: AdhanLibraryManager,
) : ViewModel() {

    fun fetchLocation() {
        viewModelScope.launch(Dispatchers.IO) {
            val (lat, lng) = dataStoreManager.getLocation().first()

            if (lat != null && lng != null) {
                Log.e("MainViewModel", "Location already saved")
                return@launch
            }

            when (val result = locationManager.getCurrentLocationInfo()) {
                is LocationResult.Loading -> {
                    Log.d("MainViewModel", "Fetching current location...")
                }

                is LocationResult.Success -> {
                    Log.d("MainViewModel", "Location fetched successfully $result")
                    dataStoreManager.saveLocation(
                        lat = result.locationInfo.lat,
                        lng = result.locationInfo.lng,
                        city = result.locationInfo.city,
                        governorate = result.locationInfo.governorate,
                        country = result.locationInfo.country
                    )
                }

                LocationResult.Error -> {
                    Log.e("MainViewModel", "Fetching current location failed")
                }
            }
        }
    }


    fun useCairoAsDefault(): LocationInfo {
        viewModelScope.launch {
            dataStoreManager.saveLocation(
                lat = 30.0444,
                lng = 31.2357,
                city = "",
                governorate = "القاهرة",
                country = "مصر"
            )
        }
        return LocationInfo(
            lat = 30.0444,
            lng = 31.2357,
            city = "",
            governorate = "القاهرة",
            country = "مصر"
        )
    }

}