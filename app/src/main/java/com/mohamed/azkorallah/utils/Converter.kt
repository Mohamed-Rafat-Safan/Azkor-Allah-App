package com.mohamed.azkorallah.utils

import com.batoulapps.adhan2.Prayer
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
object Converter {
    fun hijriMonthName(month: Int): String {
        return listOf(
            "محرم",
            "صفر",
            "ربيع الأول",
            "ربيع الآخر",
            "جمادى الأولى",
            "جمادى الآخرة",
            "رجب",
            "شعبان",
            "رمضان",
            "شوال",
            "ذو القعدة",
            "ذو الحجة"
        )[month - 1]
    }


    fun gregorianMonthName(month: Int): String {
        return listOf(
            "يناير",
            "فبراير",
            "مارس",
            "أبريل",
            "مايو",
            "يونيو",
            "يوليو",
            "أغسطس",
            "سبتمبر",
            "أكتوبر",
            "نوفمبر",
            "ديسمبر"
        )[month - 1]
    }

    fun prayerNameArabic(type: Prayer): String {
        return when (type) {
            Prayer.FAJR -> "الفجر"
            Prayer.SUNRISE -> "الشروق"
            Prayer.DHUHR -> "الظهر"
            Prayer.ASR -> "العصر"
            Prayer.MAGHRIB -> "المغرب"
            Prayer.ISHA -> "العشاء"
            Prayer.NONE -> ""
        }
    }


    fun getPrayerTimeFormatter(prayerTime: Instant): String {
        val formatter = SimpleDateFormat("hh:mm a", Locale("ar", "EG"))
        formatter.timeZone = TimeZone.getDefault()
        return formatter.format(Date(prayerTime.toEpochMilliseconds()))
    }

}