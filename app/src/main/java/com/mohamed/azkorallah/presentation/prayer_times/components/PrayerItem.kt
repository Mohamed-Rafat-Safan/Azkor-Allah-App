package com.mohamed.azkorallah.presentation.prayer_times.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.batoulapps.adhan2.Prayer
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.presentation.prayer_times.PrayerTimesItem
import com.mohamed.azkorallah.ui.theme.AccentGreen
import com.mohamed.azkorallah.ui.theme.ActivePrayerBg
import com.mohamed.azkorallah.ui.theme.BorderGreen
import com.mohamed.azkorallah.ui.theme.CardBackground
import com.mohamed.azkorallah.ui.theme.MainText
import com.mohamed.azkorallah.ui.theme.PrimaryGreen
import com.mohamed.azkorallah.ui.theme.SecondaryText
import com.mohamed.azkorallah.ui.theme.SoftCard
import com.mohamed.azkorallah.ui.theme.SunBg
import com.mohamed.azkorallah.ui.theme.SunYellow


@Composable
fun PrayerItem(
    prayerTimesItem: PrayerTimesItem,
    leftIcon: ImageVector,
    isCurrentPrayer: Boolean = false,
    isNotificationEnabled: Boolean,
    notificationChecked: (PrayerTimesItem, Boolean) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(85.dp)
            .padding(vertical = 8.dp)
            .background(
                if (isCurrentPrayer) ActivePrayerBg else CardBackground,
                RoundedCornerShape(16.dp)
            )
            .border(
                if (isCurrentPrayer) 1.dp else 0.dp,
                BorderGreen,
                RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically
        ) {

            // Prayer times icon
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        when {
                            isCurrentPrayer -> PrimaryGreen
                            prayerTimesItem.type == Prayer.SUNRISE -> SunBg
                            else -> SoftCard
                        }
                    ), contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = leftIcon,
                    contentDescription = null,
                    tint = when {
                        isCurrentPrayer -> Color.White
                        prayerTimesItem.type == Prayer.SUNRISE -> SunYellow
                        else -> PrimaryGreen
                    },
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // 🕌 Prayer Name + Time
            Column(
                modifier = Modifier.weight(1f), horizontalAlignment = Alignment.Start
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = prayerTimesItem.name,
                        color = MainText,
                        fontSize = 18.sp,
                        fontFamily = FontFamily(Font(R.font.rubik_medium))
                    )

                    if (isCurrentPrayer) {
                        Spacer(modifier = Modifier.width(8.dp))

                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .background(
                                    color = PrimaryGreen, shape = CircleShape
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${prayerTimesItem.time}",
                    color = if (isCurrentPrayer) PrimaryGreen else SecondaryText,
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.rubik_regular))
                )
            }

            // 🔔 Notification Icon
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(50.dp))
                    .background(
                        if (isNotificationEnabled) AccentGreen else SoftCard
                    )
                    .clickable {
                        if (prayerTimesItem.type != Prayer.SUNRISE) {
                            notificationChecked(
                                prayerTimesItem, !isNotificationEnabled
                            )
                        }
                    }, contentAlignment = Alignment.Center
            ) {
                Icon(  // Icons.Default.NotificationsActive
                    imageVector = if (isNotificationEnabled) if (isCurrentPrayer) Icons.Default.NotificationsActive
                    else Icons.Default.Notifications
                    else Icons.Default.NotificationsOff,
                    contentDescription = null,
                    tint = if (isNotificationEnabled) Color.White else SecondaryText,
                    modifier = Modifier.size(18.dp)
                )
            }

        }
    }
}
