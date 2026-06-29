package com.mohamed.azkorallah.presentation.quran.quran_pages.components

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import com.mohamed.azkorallah.domain.model.quran.QuranPage
import com.mohamed.azkorallah.presentation.common.ImageWithCenteredNumber
import com.mohamed.azkorallah.utils.Constant.SAVES_PAGE_MARK
import com.mohamed.azkorallah.utils.Constant.SHARED_PREFERENCES

@Composable
fun PagesCard(
    quranPage: QuranPage,
    onPageClick: (pageNum: Int) -> Unit = {},
) {
    val prefs = LocalContext.current.getSharedPreferences(SHARED_PREFERENCES, Context.MODE_PRIVATE)
    val savedPageMark = prefs.getInt(SAVES_PAGE_MARK, -1)

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        HorizontalDivider(
            color = Color.Gray,
            thickness = 1.dp,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .clickable { onPageClick(quranPage.page) },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(100.dp)
                        .fillMaxHeight()
                        .background(colorResource(R.color.coffee)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = quranPage.page.toString(),
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center,
                        color = Color.Black,
                    )
                }

                Spacer(modifier = Modifier.width(30.dp))

                Image(
                    painter = if (quranPage.soraType == "Medinan") painterResource(R.drawable.madany) else painterResource(
                        R.drawable.maky
                    ),
                    contentDescription = "surahType",
                    modifier = Modifier.size(30.dp)
                )

                Spacer(modifier = Modifier.width(20.dp))

                if (savedPageMark == quranPage.page) {
                    Spacer(modifier = Modifier.width(20.dp))

                    Image(
                        painter = painterResource(R.drawable.ic_bookmark_fille),
                        contentDescription = "Bookmark",
                        colorFilter = ColorFilter.tint(colorResource(R.color.light_red)),
                        modifier = Modifier
                            .fillMaxHeight()
                            .width(16.dp)
                            .align(Alignment.Top),
                        contentScale = ContentScale.Crop
                    )
                }

            }

            Row(
                modifier = Modifier.padding(end = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = quranPage.soraNameAr,
                    fontSize = 26.sp,
                    fontFamily = FontFamily(Font(R.font.decotype)),
                    color = Color.Black,
                )

                Spacer(modifier = Modifier.width(8.dp))

                ImageWithCenteredNumber(number = quranPage.soraNum.toString())
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSurahCard() {
    PagesCard(
        quranPage = QuranPage(
            page = 1,
            soraNum = 1,
            soraNameAr = "الفاتحة",
            soraNameEn = "Al-Fatiha",
            soraType = "Medinan"
        )
    )
}