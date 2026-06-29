package com.mohamed.azkorallah.presentation.qibla_direction.components

import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.ui.theme.PrimaryGreen

@Composable
fun QiblaHeader(
    locationName: String,
    onCurrentLocationClicked: () -> Unit
) {

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "location",
                    tint = PrimaryGreen,
                    modifier = Modifier.size(26.dp)
                )

                Spacer(modifier = Modifier.width(6.dp))

                Column {
                    Text(
                        "المدينة الحالية", color = PrimaryGreen, fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.rubik_regular)),
                    )

                    Text(
                        text = locationName,
                        color = Color.Black,
                        fontSize = 12.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontFamily = FontFamily(Font(R.font.rubik_medium)),
                    )
                }
            }

            val interactionSource = remember { MutableInteractionSource() }

            IconButton(
                onClick = {
                    onCurrentLocationClicked()
                },
                interactionSource = interactionSource,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .indication(
                        interactionSource = interactionSource, indication = ripple(
                            color = Color.White, bounded = true
                        )
                    )
            ) {
                Icon(
                    imageVector = Icons.Default.MyLocation,
                    contentDescription = "Change current location",
                    tint = PrimaryGreen,
                    modifier = Modifier.size(26.dp)
                )
            }

        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "اتجاه القبلة",
            fontSize = 32.sp,
            color = Color(0xFF1C3D2B),
            fontFamily = FontFamily(Font(R.font.hafs)),
        )
    }

}
