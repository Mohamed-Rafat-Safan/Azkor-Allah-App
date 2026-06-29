@file:OptIn(ExperimentalTime::class)

package com.mohamed.azkorallah.presentation.prayer_times

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.presentation.prayer_times.components.PrayerItem
import com.mohamed.azkorallah.ui.theme.AccentGreen
import com.mohamed.azkorallah.ui.theme.BorderGreen
import com.mohamed.azkorallah.ui.theme.DarkGreen
import com.mohamed.azkorallah.ui.theme.LightGreen
import com.mohamed.azkorallah.ui.theme.MainBeige
import com.mohamed.azkorallah.ui.theme.MainText
import com.mohamed.azkorallah.ui.theme.MosqueOverlay
import com.mohamed.azkorallah.ui.theme.PrimaryGreen
import com.mohamed.azkorallah.ui.theme.SecondaryText
import com.mohamed.azkorallah.ui.theme.SoftCard
import com.mohamed.azkorallah.utils.CommonFunction.getTodayDate
import com.mohamed.azkorallah.utils.Converter.getPrayerTimeFormatter
import com.mohamed.azkorallah.utils.Converter.prayerNameArabic
import com.mohamed.azkorallah.utils.LocationResult
import kotlin.time.ExperimentalTime

@Composable
fun PrayerTimesScreen(
    viewModel: PrayerTimesViewModel = hiltViewModel()
) {
    val changeCurrentLocationState by viewModel.changeCurrentLocationState.collectAsState()

    if (changeCurrentLocationState is LocationResult.Loading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MainBeige)
                .statusBarsPadding(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }

    }


    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBeige)
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        item { LocationHeader(viewModel = viewModel) }
        item { Spacer(Modifier.height(16.dp)) }
        item { CurrentPrayerCard(viewModel = viewModel) }
        item { Spacer(Modifier.height(24.dp)) }
        item { PrayerTimesList(viewModel = viewModel) }
    }
}


@Composable
fun LocationHeader(viewModel: PrayerTimesViewModel) {
    Column(
        modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val locationState by viewModel.locationState.collectAsState()

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "location",
                    tint = PrimaryGreen,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        "المدينة الحالية", color = DarkGreen, fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.rubik_regular)),
                    )

                    Text(
                        text = listOfNotNull(
                            locationState.getOrNull(0),
                            locationState.getOrNull(1),
                            locationState.getOrNull(2)
                        ).joinToString(" - "),
                        color = MainText,
                        fontSize = 14.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontFamily = FontFamily(Font(R.font.rubik_medium)),
                    )
                }
            }

            val interactionSource = remember { MutableInteractionSource() }
            IconButton(
                onClick = {
                    viewModel.getCurrentLocation()
                },
                interactionSource = interactionSource,
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .indication(
                        interactionSource = interactionSource, indication = ripple(
                            color = PrimaryGreen, bounded = true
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

        Text(
            text = getTodayDate(),
            color = PrimaryGreen,
            fontSize = 16.sp,
            fontFamily = FontFamily(Font(R.font.rubik_regular)),
            modifier = Modifier.padding(vertical = 18.dp)
        )
    }

}

@Composable
fun CurrentPrayerCard(viewModel: PrayerTimesViewModel) {
    val currentPrayerName by viewModel.currentPrayerState.collectAsState()
    val remainingTime by viewModel.remainingTimeState.collectAsState()
    val nextPrayer by viewModel.nextPrayerState.collectAsState()

    val notificationFlow = remember(currentPrayerName) {
        viewModel.notificationFlow(currentPrayerName)
    }
    val isNotificationEnabled by notificationFlow.collectAsState(initial = false)


    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(SoftCard)
    ) {
        Image(
            painter = painterResource(R.drawable.mosque_prayer_time),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillHeight,
            colorFilter = ColorFilter.tint(MosqueOverlay)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .align(Alignment.BottomCenter)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent, LightGreen
                        )
                    )
                )
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SoftCard.copy(alpha = 0.85f))
                .padding(16.dp)
        ) {
            Column {
                Text(
                    text = "الصلاة الحالية",
                    color = DarkGreen,
                    fontSize = 16.sp,
                    fontFamily = FontFamily(Font(R.font.rubik_regular)),
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = "ينتهي ${prayerNameArabic(currentPrayerName)} خلال $remainingTime",
                    color = MainText,
                    fontSize = 24.sp,
                    fontFamily = FontFamily(Font(R.font.rubik_medium)),
                )

                Spacer(Modifier.height(36.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    val prayerState =
                        if (isNotificationEnabled) stringResource(R.string.prayerActive)
                        else stringResource(R.string.prayerNotActive)

                    Column {
                        nextPrayer?.let { nextPrayer ->
                            val timeText = nextPrayer.time?.let {
                                getPrayerTimeFormatter(it)
                            } ?: "--:--"

                            Text(
                                text = "التالي: ${prayerNameArabic(nextPrayer.name)} الساعة $timeText",
                                color = MainText,
                                fontSize = 16.sp,
                                fontFamily = FontFamily(Font(R.font.rubik_regular)),
                            )
                        }


                        Spacer(Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (isNotificationEnabled) Icons.Default.NotificationsActive
                                else Icons.Default.NotificationsOff,
                                contentDescription = "Notification State",
                                tint = if (isNotificationEnabled) PrimaryGreen else SecondaryText,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "تنبيهات الاذان $prayerState",
                                color = SecondaryText,
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.rubik_regular)),
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .background(
                                if (isNotificationEnabled) AccentGreen else Color.Transparent,
                                RoundedCornerShape(50)
                            )
                            .border(
                                1.dp,
                                if (isNotificationEnabled) AccentGreen else BorderGreen,
                                RoundedCornerShape(50)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "الأذان: $prayerState",
                            color = if (isNotificationEnabled) Color.White else MainText,
                            fontSize = 12.sp,
                            fontFamily = FontFamily(Font(R.font.rubik_medium)),
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun PrayerTimesList(
    viewModel: PrayerTimesViewModel
) {
    val prayerTimesState by viewModel.todayPrayerTimesState.collectAsState()
    val currentPrayerName by viewModel.currentPrayerState.collectAsState()

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "مواقيت الصلاة",
                color = DarkGreen,
                fontSize = 20.sp,
                fontFamily = FontFamily(Font(R.font.rubik_bold)),
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(SoftCard)
                    .border(
                        1.dp,
                        BorderGreen,
                        RoundedCornerShape(50)
                    )
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "6 مواقيت",
                    color = PrimaryGreen,
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.rubik_regular))
                )
            }

        }

        Spacer(Modifier.height(16.dp))

        for (item in listPrayerTimes) {
            val isNotificationEnabled by viewModel.notificationFlow(item.type)
                .collectAsState(initial = false)

            prayerTimesState?.let {
                val prayerTimeInstant = it.timeForPrayer(item.type)

                PrayerItem(
                    prayerTimesItem = item.copy(
                        time = prayerTimeInstant?.let { instant ->
                            getPrayerTimeFormatter(instant)
                        } ?: "--:--"
                    ),
                    leftIcon = item.prayerIcon,
                    isCurrentPrayer = currentPrayerName == item.type,
                    isNotificationEnabled = isNotificationEnabled,
                    notificationChecked = { prayerItem, enabled ->
                        viewModel.toggleNotification(prayerItem.type, enabled)
                    }
                )
            }

        }

        Spacer(Modifier.height(10.dp))
    }
}

