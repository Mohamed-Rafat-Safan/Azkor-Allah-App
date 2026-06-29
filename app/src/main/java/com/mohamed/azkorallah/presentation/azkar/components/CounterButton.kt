package com.mohamed.azkorallah.presentation.azkar.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.ui.theme.Canary
import com.mohamed.azkorallah.ui.theme.DarkGreen

@Composable
fun CounterButton(
    maxCount: Int,
    count: Int,
    onCountClicked: () -> Unit,
) {
    val progress = if (maxCount > 0) count.toFloat() / maxCount else 0f
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        label = ""
    )

    val backgroundColor by animateColorAsState(
        targetValue = when {
            count > 0 -> Canary        // Orange while counting
            else -> DarkGreen             // Dark green at first
        },
        label = ""
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(70.dp)
    ) {

        // 🔵 Progress Circle حوالين الزر
        CircularProgressIndicator(
            progress = { animatedProgress },
            strokeWidth = 4.dp,
            color = backgroundColor,
            modifier = Modifier.matchParentSize()
        )

        // 🔘 الزر نفسه
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
                .background(backgroundColor)
                .clickable {
                    onCountClicked()
                }
        ) {
            Text(
                text = "$count/$maxCount",
                color = Color.White,
                textAlign = TextAlign.Center,
                fontFamily = FontFamily(Font(R.font.rubik_regular))
            )
        }
    }
}