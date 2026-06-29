package com.mohamed.azkorallah.presentation.qibla_direction.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mohamed.azkorallah.R
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun KaabaOnCircle(rotation: Float) {

    val radius = 130f // نفس حجم compass تقريباً

    val angleRad = Math.toRadians((rotation - 90).toDouble())

    val x = radius * cos(angleRad)
    val y = radius * sin(angleRad)

    Image(
        painter = painterResource(R.drawable.maky),
        contentDescription = "Kaaba",
        modifier = Modifier
            .size(42.dp)
            .offset(x.dp, y.dp)
    )
}
