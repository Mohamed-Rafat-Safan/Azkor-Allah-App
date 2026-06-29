package com.mohamed.azkorallah.domain.model.quran

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class QuranJoza(
    val jozaNum: Int,
    val jozaName: String,
    val startPage: Int,
    val endPage: Int,
) : Parcelable