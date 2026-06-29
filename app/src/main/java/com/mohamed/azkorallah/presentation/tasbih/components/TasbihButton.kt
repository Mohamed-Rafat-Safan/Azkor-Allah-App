package com.mohamed.azkorallah.presentation.tasbih.components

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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.ui.theme.Canary
import com.mohamed.azkorallah.ui.theme.DarkGreen

@Composable
fun TasbihButton(
    count: Int,
    completedNum: Int,
    onCountClicked: () -> Unit,
) {

    val progress = if (count > 0) completedNum.toFloat() / count else 0f
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        label = ""
    )

    val backgroundColor by animateColorAsState(
        targetValue = when {
            completedNum > 0 -> Canary        // Orange while counting
            else -> DarkGreen             // Dark green at first
        },
        label = ""
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(140.dp)
            .drawBehind {
                val strokeWidth = 3.dp.toPx()
                val extraPadding = 10.dp.toPx() // The distance by which the circle will grow

                val radius = (size.minDimension / 2) + extraPadding

                drawCircle(
                    color = Color.Gray,
                    radius = radius,
                    style = Stroke(
                        width = strokeWidth,
                        pathEffect = PathEffect.dashPathEffect(
                            floatArrayOf(12f, 12f),
                            0f
                        )
                    )
                )
            }
    ) {

        // 🔵 Progress Circle
        CircularProgressIndicator(
            progress = { animatedProgress },
            strokeWidth = 6.dp,
            color = backgroundColor,
            trackColor = Color.LightGray,
            modifier = Modifier.matchParentSize()
        )


        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(115.dp)
                .clip(CircleShape)
                .background(backgroundColor)
                .clickable {
                    onCountClicked()
                }
        ) {
            Text(
                text = if (count == 0) "$completedNum" else "$completedNum/$count",
                fontSize = 20.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
                fontFamily = FontFamily(Font(R.font.rubik_regular)),
            )
        }
    }
}