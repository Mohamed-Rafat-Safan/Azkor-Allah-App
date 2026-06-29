package com.mohamed.azkorallah.domain.model.prayer_times

data class LocationInfo(
    val lat: Double,
    val lng: Double,
    val country: String?,
    val governorate: String?,
    val city: String?
)
