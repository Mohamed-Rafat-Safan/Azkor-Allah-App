package com.mohamed.azkorallah.presentation.radio.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mohamed.azkorallah.ui.theme.DarkGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomSliderVolume(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    Slider(
        value = value,
        onValueChange = onValueChange,

        modifier = modifier
            .fillMaxWidth()
            .height(20.dp),

        colors = SliderDefaults.colors(
            thumbColor = DarkGreen,
            activeTrackColor = Color(0xFF5A6F5D), // الجزء اليمين
            inactiveTrackColor = Color.White, // الجزء الشمال
        ),

        thumb = {
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .background(
                        color = Color(0xFF0B3D1E),
                        shape = CircleShape
                    )
            )
        },

        track = { sliderPositions ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(50))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFDADADA))
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth(sliderPositions.value)
                        .fillMaxHeight()
                        .background(Color(0xFF5A6F5D))
                )
            }
        }
    )
}