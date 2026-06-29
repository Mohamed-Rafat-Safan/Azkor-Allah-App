package com.mohamed.azkorallah.data.data_sources.local.adhanLibrary

import com.batoulapps.adhan2.CalculationMethod
import com.batoulapps.adhan2.Coordinates
import com.batoulapps.adhan2.PrayerTimes
import com.batoulapps.adhan2.data.DateComponents
import java.util.Calendar

class AdhanLibraryManager {

    fun getPrayerTimes(
        latitude: Double,
        longitude: Double
    ): PrayerTimes {
        // Coordinates
        val coordinates = Coordinates(latitude, longitude)

        // Calculation method (Egypt)
        val params = CalculationMethod.EGYPTIAN.parameters

        val calendar = Calendar.getInstance()
        val dateComponents = DateComponents(
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH) + 1,
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        // Calculating prayer times
        val prayerTimes = PrayerTimes(coordinates, dateComponents, params)

        return prayerTimes
    }


    fun getNextDayPrayerTimes(
        latitude: Double,
        longitude: Double
    ): PrayerTimes {

        // Coordinates
        val coordinates = Coordinates(latitude, longitude)

        // Calculation method (Egypt)
        val params = CalculationMethod.EGYPTIAN.parameters

        // Current time
        val calendar = Calendar.getInstance()

        // Move to tomorrow
        calendar.add(Calendar.DAY_OF_MONTH, 1)

        val dateComponents = DateComponents(
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH) + 1,
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        return PrayerTimes(coordinates, dateComponents, params)
    }

}
