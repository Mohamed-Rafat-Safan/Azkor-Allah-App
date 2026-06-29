package com.mohamed.azkorallah.domain.model.azkar

import com.google.gson.annotations.SerializedName

data class AzkarCategory(
    val id: Int,
    val category: String,
    val audio: String,
    val filename: String,
    @SerializedName("array")
    val zekrList: List<Zekr>
)