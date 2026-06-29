package com.mohamed.azkorallah.domain.model.azkar

data class Zekr(
    val id: Int,
    val text: String,
    val description: String,
    val count: Int,
    val audio: String,
    val filename: String,
    var clickedCount: Int = 0
)