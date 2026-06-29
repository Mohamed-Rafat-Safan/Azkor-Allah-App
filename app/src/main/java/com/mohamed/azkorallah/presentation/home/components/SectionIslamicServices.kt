package com.mohamed.azkorallah.presentation.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.utils.Screen


@Composable
fun SectionIslamicServices(
    onServiceCardClick: (Screen) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ServiceCard(
                icon = R.drawable.qibla,
                title = stringResource(R.string.qibla),
                onCardClick = { onServiceCardClick(Screen.QiblaDirection) },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )

            ServiceCard(
                icon = R.drawable.azan,
                title = stringResource(R.string.prayerTimes),
                onCardClick = { onServiceCardClick(Screen.PrayerTimes) },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )

            ServiceCard(
                icon = R.drawable.moshaf,
                title = stringResource(R.string.quran),
                onCardClick = { onServiceCardClick(Screen.Quran) },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )

        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            ServiceCard(
                icon = R.drawable.radio,
                title = stringResource(R.string.quran_radio),
                onCardClick = { onServiceCardClick(Screen.Radio) },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )

            ServiceCard(
                icon = R.drawable.tasbih,
                title = stringResource(R.string.tasbih),
                onCardClick = { onServiceCardClick(Screen.Tasbih) },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )

            ServiceCard(
                icon = R.drawable.doaa,
                title = stringResource(R.string.azkar),
                onCardClick = { onServiceCardClick(Screen.Azkar) },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )
        }

    }
}


@Preview(showBackground = true)
@Composable
private fun PreviewSectionIslamicServices() {
    SectionIslamicServices({})
}