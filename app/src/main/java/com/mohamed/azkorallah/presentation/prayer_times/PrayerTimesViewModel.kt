package com.mohamed.azkorallah.presentation.prayer_times

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.batoulapps.adhan2.Prayer
import com.batoulapps.adhan2.PrayerTimes
import com.mohamed.azkorallah.data.data_sources.local.adhanLibrary.AdhanLibraryManager
import com.mohamed.azkorallah.data.data_sources.local.dataStore.DataStoreManager
import com.mohamed.azkorallah.data.data_sources.local.location.LocationManager
import com.mohamed.azkorallah.domain.model.prayer_times.NextPrayer
import com.mohamed.azkorallah.domain.use_case.prayerTimes.PrayerReschedulingUseCase
import com.mohamed.azkorallah.presentation.alarm.AlarmScheduler
import com.mohamed.azkorallah.utils.LocationResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import java.util.Date
import java.util.TimeZone
import javax.inject.Inject
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
@HiltViewModel
class PrayerTimesViewModel @Inject constructor(
    private val locationManager: LocationManager,
    private val dataStoreManager: DataStoreManager,
    private val adhanLibraryManager: AdhanLibraryManager,
    private val alarmScheduler: AlarmScheduler,
    private val prayerReschedulingUseCase: PrayerReschedulingUseCase
) : ViewModel() {

    private val _locationState = MutableStateFlow(listOf(""))
    val locationState = _locationState.asStateFlow()

    private val _todayPrayerTimesState = MutableStateFlow<PrayerTimes?>(null)
    val todayPrayerTimesState = _todayPrayerTimesState.asStateFlow()

    private val _tomorrowPrayerTimesState = MutableStateFlow<PrayerTimes?>(null)

    private val _currentPrayerState = MutableStateFlow(Prayer.NONE)
    val currentPrayerState = _currentPrayerState.asStateFlow()

    private val _nextPrayerState = MutableStateFlow<NextPrayer?>(NextPrayer(Prayer.NONE, null))
    val nextPrayerState = _nextPrayerState.asStateFlow()

    private val _remainingTimeState = MutableStateFlow("00:00:00")
    val remainingTimeState = _remainingTimeState.asStateFlow()

    private val _changeCurrentLocationState =
        MutableStateFlow<LocationResult>(LocationResult.Loading)
    val changeCurrentLocationState = _changeCurrentLocationState.asStateFlow()


    init {
        getTodayAndNextDayPrayerTimes()
        getLocationInfo()
        getCurrentPrayer()
        getNextPrayer()
        startRemainingTimeCountdown()

//        val alarmTime = Clock.System.now() + 2.minutes
//
//        alarmScheduler.schedulePrayerAlarm(
//            prayerType = Prayer.FAJR,
//            prayerTime = alarmTime
//        )
    }

    private fun getTodayAndNextDayPrayerTimes() {
        viewModelScope.launch {
            // جمع currentLocation
            dataStoreManager.getLocation().collect { location ->
                val lat = location.first ?: return@collect
                val lng = location.second ?: return@collect

                val todayPrayerTimes = adhanLibraryManager.getPrayerTimes(lat, lng)
                val tomorrowPrayerTimes = adhanLibraryManager.getNextDayPrayerTimes(lat, lng)

                _todayPrayerTimesState.value = todayPrayerTimes
                _tomorrowPrayerTimesState.value = tomorrowPrayerTimes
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
                        triple.second ?: "القاهرة",
                        triple.third ?: "مصر"
                    )
                }
            }
        }
    }


    fun toggleNotification(type: Prayer, enabled: Boolean) {
        val key = PrayerNotificationKeys.fromType(type)
        viewModelScope.launch {
            dataStoreManager.saveNotification(prayer = key, enabled)
        }

        if (enabled) {
            val prayerTime = todayPrayerTimesState.value?.timeForPrayer(type) ?: return
            val now = Clock.System.now()

            if (prayerTime > now) {
                alarmScheduler.schedulePrayerAlarm(
                    prayerType = type,
                    prayerTime = prayerTime
                )
            }
        } else {
            alarmScheduler.cancelPrayerAlarm(type)
        }
    }

    fun notificationFlow(type: Prayer): Flow<Boolean> {
        if (type == Prayer.SUNRISE) {
            return flowOf(false)
        }

        val key = PrayerNotificationKeys.fromType(type)
        return dataStoreManager.getNotification(prayer = key)
    }

    fun getCurrentPrayer() {
        viewModelScope.launch {
            _todayPrayerTimesState.collect { prayerTimes ->
                prayerTimes?.let {
                    val currentPrayerName: Prayer = it.currentPrayer(Clock.System.now())

                    if (currentPrayerName == Prayer.NONE) {
                        _currentPrayerState.value = Prayer.ISHA
                        return@collect
                    }

                    _currentPrayerState.value = currentPrayerName
                }
            }
        }
    }

    fun getNextPrayer() {
        viewModelScope.launch {
            _todayPrayerTimesState.collect { prayerTimes ->
                prayerTimes?.let {

                    if (it.currentPrayer(Clock.System.now()) == Prayer.ISHA) {
                        getNextPrayerAfterIsha()
                    } else {
                        val nextPrayerName: Prayer = it.nextPrayer(Clock.System.now())
                        val nextPrayerTime: Instant? = it.timeForPrayer(nextPrayerName)

                        _nextPrayerState.value = NextPrayer(
                            name = nextPrayerName,
                            time = nextPrayerTime
                        )
                    }
                }
            }
        }
    }


    fun startRemainingTimeCountdown() {
        viewModelScope.launch {
            nextPrayerState.collect { nextPrayer ->

                val prayerInstant = nextPrayer?.time ?: return@collect

                val prayerMillis = prayerInstant.toEpochMilliseconds()

                remainingTimeFlow(prayerMillis).collect { time ->
                    _remainingTimeState.value = time
                }
            }
        }
    }


    fun remainingTimeFlow(prayerTime: Long): Flow<String> = flow {
        while (true) {
            val remainingMillis = (prayerTime - System.currentTimeMillis()).coerceAtLeast(0)
            val totalSeconds = remainingMillis / 1000
            val hours = totalSeconds / 3600
            val minutes = (totalSeconds % 3600) / 60
            val seconds = totalSeconds % 60
            emit("%02d:%02d:%02d".format(hours, minutes, seconds))
            if (remainingMillis <= 0) break
            delay(1000L)
        }
    }.flowOn(Dispatchers.Default)


    fun getNextPrayerAfterIsha() {
        viewModelScope.launch {
            _tomorrowPrayerTimesState.collect { tomorrowPrayerTimes ->
                tomorrowPrayerTimes?.let {
                    val prayerTime: Instant? = it.timeForPrayer(Prayer.FAJR)

                    _nextPrayerState.value = NextPrayer(
                        name = Prayer.FAJR,
                        time = prayerTime
                    )
                }
            }
        }
    }


    fun getCurrentLocation() {
        viewModelScope.launch(Dispatchers.IO) {
            _changeCurrentLocationState.value = LocationResult.Loading

            when (val result = locationManager.getCurrentLocationInfo()) {
                is LocationResult.Loading -> {}

                is LocationResult.Success -> {
                    _changeCurrentLocationState.value = LocationResult.Success(result.locationInfo)

                    // حفظ الموقع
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
                    _changeCurrentLocationState.value = LocationResult.Error
                    Log.e("PrayerTimesViewModel", "Fetching current location failed")
                }
            }
        }
    }


    // if true in summer time , if false Winter time
    fun isSummerTime(): Boolean {
        val timeZone = TimeZone.getTimeZone("Africa/Cairo")

        return timeZone.inDaylightTime(Date())
    }

}