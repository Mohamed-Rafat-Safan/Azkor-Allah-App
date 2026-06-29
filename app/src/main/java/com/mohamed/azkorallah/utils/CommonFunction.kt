package com.mohamed.azkorallah.utils

import com.mohamed.azkorallah.utils.Converter.gregorianMonthName
import com.mohamed.azkorallah.utils.Converter.hijriMonthName
import org.threeten.bp.LocalDate
import org.threeten.bp.chrono.HijrahDate
import org.threeten.bp.temporal.ChronoField

object CommonFunction {

    fun getTodayDate(): String {
        val today = LocalDate.now()
        val hijriDate = HijrahDate.from(today)

        val hijriDay = hijriDate.get(ChronoField.DAY_OF_MONTH)
        val hijriMonth = hijriMonthName(hijriDate.get(ChronoField.MONTH_OF_YEAR))
        val hijriYear = hijriDate.get(ChronoField.YEAR)

        val gregorianDay = today.dayOfMonth
        val gregorianMonth = gregorianMonthName(today.monthValue)
        val gregorianYear = today.year

        return "$hijriDay $hijriMonth $hijriYear • $gregorianDay $gregorianMonth $gregorianYear"
    }

}