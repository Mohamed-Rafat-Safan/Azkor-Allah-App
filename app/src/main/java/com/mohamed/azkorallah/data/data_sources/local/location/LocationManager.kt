package com.mohamed.azkorallah.data.data_sources.local.location

import android.annotation.SuppressLint
import android.content.Context
import android.location.Geocoder
import com.mohamed.azkorallah.domain.model.prayer_times.LocationInfo
import com.mohamed.azkorallah.utils.LocationResult
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.Locale
import javax.inject.Inject
import kotlin.coroutines.resume

class LocationManager @Inject constructor(
    private val context: Context
) {

    private val fusedClient = LocationServices.getFusedLocationProviderClient(context)

    @SuppressLint("MissingPermission")
    suspend fun getCurrentLocationInfo(): LocationResult =
        suspendCancellableCoroutine { cont ->

            fusedClient.lastLocation.addOnSuccessListener { location ->

                    if (!cont.isActive) return@addOnSuccessListener  // اتأكد إن continuation لسه active

                    if (location == null) {
                        cont.resume(LocationResult.Error)
                        return@addOnSuccessListener
                    }

                    try {
                        val geocoder = Geocoder(context, Locale.getDefault())
                        val addresses = geocoder.getFromLocation(location.latitude, location.longitude, 1)
                        val address = addresses?.firstOrNull()

                        cont.resume(
                            LocationResult.Success(
                                LocationInfo(
                                    lat = location.latitude,
                                    lng = location.longitude,
                                    country = address?.countryName,
                                    governorate = address?.adminArea,
                                    city = address?.locality
                                )
                            )
                        )

                    } catch (e: Exception) {
                        cont.resume(
                            LocationResult.Success(
                                LocationInfo(
                                    lat = location.latitude,
                                    lng = location.longitude,
                                    country = null,
                                    governorate = null,
                                    city = null
                                )
                            )
                        )
                    }
                }
                .addOnFailureListener {
                    if (cont.isActive) cont.resume(LocationResult.Error)
                }
        }

}
