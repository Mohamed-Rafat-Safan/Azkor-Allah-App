package com.mohamed.azkorallah.presentation.quran.quran_juza.components

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.domain.model.quran.QuranJoza
import com.mohamed.azkorallah.presentation.common.ImageWithCenteredNumber
import com.mohamed.azkorallah.utils.Constant.SAVES_PAGE_MARK
import com.mohamed.azkorallah.utils.Constant.SHARED_PREFERENCES

@Composable
fun JuzaCard(
    quranJoza: QuranJoza,
    onJuzaClick: (Int) -> Unit = {},
) {
    val prefs = LocalContext.current.getSharedPreferences(SHARED_PREFERENCES, Context.MODE_PRIVATE)
    val savedPageMark = prefs.getInt(SAVES_PAGE_MARK, -1)

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        HorizontalDivider(
            color = colorResource(R.color.dark_brown),
            thickness = 1.dp,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .clickable { onJuzaClick(quranJoza.startPage) },
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .width(60.dp)
                    .fillMaxHeight()
                    .background(colorResource(R.color.coffee)), contentAlignment = Alignment.Center
            ) {
                Text(
                    text = quranJoza.startPage.toString(),
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center,
                    color = Color.Black,
                )
            }


            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .align(Alignment.CenterVertically)
            ) {

                Text(
                    text = quranJoza.jozaName,
                    fontSize = 26.sp,
                    fontFamily = FontFamily(Font(R.font.decotype)),
                    modifier = Modifier.align(Alignment.Center),
                    color = Color.Black,
                )

                if (savedPageMark in quranJoza.startPage..quranJoza.endPage) {
                    Image(
                        painter = painterResource(R.drawable.ic_bookmark_fille),
                        contentDescription = "Bookmark",
                        colorFilter = ColorFilter.tint(colorResource(R.color.light_red)),
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(start = 16.dp)
                            .width(12.dp)
                            .fillMaxHeight(),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Box(
                modifier = Modifier
                    .width(60.dp)
                    .fillMaxHeight()
                    .background(colorResource(R.color.coffee)), contentAlignment = Alignment.Center
            ) {
                ImageWithCenteredNumber(quranJoza.jozaNum.toString())
            }

        }
    }

}


@Preview(showBackground = true)
@Composable
private fun PreviewJuzaCard() {
    JuzaCard(
        quranJoza = QuranJoza(
            jozaNum = 1,
            jozaName = "الجزء الأول",
            startPage = 1,
            endPage = 10
        )

    )
}