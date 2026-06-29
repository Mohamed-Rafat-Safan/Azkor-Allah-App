package com.mohamed.azkorallah.domain.model.quran

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class QuranPageData(
    val pageNum: Int = 0,
    val soraName: String = "",
    val jozaName: String = "",
) : Parcelable
