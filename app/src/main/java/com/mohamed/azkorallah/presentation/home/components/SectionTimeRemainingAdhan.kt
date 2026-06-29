package com.mohamed.azkorallah.presentation.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.presentation.prayer_times.PrayerTimesViewModel
import com.mohamed.azkorallah.ui.theme.PrimaryGreen
import com.mohamed.azkorallah.utils.CommonFunction.getTodayDate
import com.mohamed.azkorallah.utils.Converter.getPrayerTimeFormatter
import com.mohamed.azkorallah.utils.Converter.prayerNameArabic
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Composable
fun SectionTimeRemainingAdhan(
    prayerTimeViewModel: PrayerTimesViewModel,
) {
    val nextPrayerState by prayerTimeViewModel.nextPrayerState.collectAsState()
    val remainingTimeState by prayerTimeViewModel.remainingTimeState.collectAsState()


    Column(
        modifier = Modifier
            .padding(top = 8.dp)
            .fillMaxWidth()
            .shadow(elevation = 6.dp, shape = RoundedCornerShape(16.dp)) // الظل قبل القص
            .clip(RoundedCornerShape(16.dp))
            .background(colorResource(R.color.white))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = getTodayDate(),
            color = PrimaryGreen,
            fontSize = 16.sp,
            fontFamily = FontFamily(Font(R.font.rubik_regular)),
            modifier = Modifier.padding(top = 6.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                nextPrayerState?.let { nextPrayer ->
                    val timeText = nextPrayer.time?.let {
                        getPrayerTimeFormatter(it)
                    } ?: "--:--"

                    Text(
                        text = prayerNameArabic(nextPrayer.name),
                        fontSize = 18.sp,
                        color = colorResource(R.color.black),
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily(Font(R.font.rubik_medium))
                    )


                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = timeText,
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.rubik_regular)),
                        color = colorResource(R.color.black)
                    )

                }
            }

            Image(
                painter = painterResource(R.drawable.nabawi_mosque),
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                colorFilter = ColorFilter.tint(PrimaryGreen)
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "المتبقي",
                    fontSize = 18.sp,
                    color = colorResource(R.color.black),
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(Font(R.font.rubik_medium))
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = remainingTimeState,
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.rubik_regular)),
                    color = Color.Black
                )

            }
        }

    }

}

//
//@Preview(showBackground = true)
//@Composable
//private fun PreviewSectionTimeRemainingAdhan() {
//    SectionTimeRemainingAdhan()
//}