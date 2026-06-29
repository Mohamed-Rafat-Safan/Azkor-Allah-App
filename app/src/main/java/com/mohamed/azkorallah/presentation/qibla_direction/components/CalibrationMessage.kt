package com.mohamed.azkorallah.presentation.qibla_direction.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ScreenRotation
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.ui.theme.DarkGreen

@Composable
fun CalibrationMessage() {

    Row(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .background(
                Color(0xFFE9E9DF),
                RoundedCornerShape(50.dp)
            )
            .padding(horizontal = 18.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = Icons.Default.ScreenRotation,
            contentDescription = null,
            tint = DarkGreen
        )

        Spacer(Modifier.width(10.dp))

        Text(
            text = "يرجى وضع الهاتف بشكل مسطح للحصول على أفضل دقة",
            color = DarkGreen,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            fontFamily = FontFamily(Font(R.font.rubik_medium))
        )
    }
}
