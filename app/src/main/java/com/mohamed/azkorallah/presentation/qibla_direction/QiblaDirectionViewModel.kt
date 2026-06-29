package com.mohamed.azkorallah.presentation.qibla_direction

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.batoulapps.adhan2.Coordinates
import com.batoulapps.adhan2.Qibla
import com.mohamed.azkorallah.data.data_sources.local.dataStore.DataStoreManager
import com.mohamed.azkorallah.data.data_sources.local.location.LocationManager
import com.mohamed.azkorallah.domain.use_case.prayerTimes.PrayerReschedulingUseCase
import com.mohamed.azkorallah.domain.use_case.qiblaDirection.CompassSensorUseCase
import com.mohamed.azkorallah.utils.LocationResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QiblaDirectionViewModel @Inject constructor(
    private val locationManager: LocationManager,
    private val dataStoreManager: DataStoreManager,
    private val compassSensorUseCase: CompassSensorUseCase,
    private val prayerReschedulingUseCase: PrayerReschedulingUseCase
) : ViewModel() {

    private val _qiblaDirectionState = MutableStateFlow(0f)
    val qiblaDirectionState = _qiblaDirectionState.asStateFlow()

    private val _azimuthState = MutableStateFlow(0f)
    val azimuthState = _azimuthState.asStateFlow()

    private val _locationState = MutableStateFlow(listOf(""))
    val locationState = _locationState.asStateFlow()


    init {
        calculateQibla()
        observerAzimuth()
        getLocationInfo()
    }

    private fun calculateQibla() {
        viewModelScope.launch {
            dataStoreManager.getLocation().collect { location ->
                val lat = location.first ?: return@collect
                val lng = location.second ?: return@collect

                val coordinates = Coordinates(lat, lng)
                val qibla = Qibla(coordinates)

                _qiblaDirectionState.value = qibla.direction.toFloat()
            }
        }
    }

    private fun getLocationInfo() {
        viewModelScope.launch {
            // جمع currentLocationInfo
            launch(Dispatchers.IO) {
                dataStoreManager.getLocationInfo().collect { triple ->
                    _locationState.value = listOf(
                        triple.first ?: "",
                        triple.second ?: "",
                        triple.third ?: ""
                    )
                }
            }
        }
    }

    fun getCurrentLocation() {
        viewModelScope.launch(Dispatchers.IO) {
            when (val result = locationManager.getCurrentLocationInfo()) {
                is LocationResult.Loading -> {}
                is LocationResult.Success -> {
                    // save current location info
                    dataStoreManager.saveLocation(
                        lat = result.locationInfo.lat,
                        lng = result.locationInfo.lng,
                        city = result.locationInfo.city,
                        governorate = result.locationInfo.governorate,
                        country = result.locationInfo.country
                    )

                    // بعد الحفظ مباشرة: إعادة جدولة المنبهات
                    prayerReschedulingUseCase.rescheduleTodayPrayerAlarms()

                }

                LocationResult.Error -> {
                    Log.e("QiblaDirectionViewModel", "Fetching current location failed")
                }
            }
        }
    }


    fun startSensor() {
        compassSensorUseCase.start()
    }

    fun stopSensor() {
        compassSensorUseCase.stop()
    }

    fun observerAzimuth() {
        viewModelScope.launch {
            compassSensorUseCase.azimuth.collect {
                _azimuthState.value = it
            }
        }
    }

}