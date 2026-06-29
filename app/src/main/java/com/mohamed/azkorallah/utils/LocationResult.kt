package com.mohamed.azkorallah.utils

import com.mohamed.azkorallah.domain.model.prayer_times.LocationInfo

sealed interface LocationResult {
    object Loading : LocationResult
    data class Success(val locationInfo: LocationInfo) : LocationResult

    object Error : LocationResult
}


