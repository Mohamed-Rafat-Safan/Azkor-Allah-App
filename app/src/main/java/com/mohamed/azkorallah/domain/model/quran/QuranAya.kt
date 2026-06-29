package com.mohamed.azkorallah.domain.model.quran

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class QuranAya(
    val ayaNum:Int,
    val ayaText:String,
    val ayaTextEmlaey:String,
    val soraName:String,
    val soraNum:Int,
    val jozzName:String,
    val page:Int
):Parcelable
