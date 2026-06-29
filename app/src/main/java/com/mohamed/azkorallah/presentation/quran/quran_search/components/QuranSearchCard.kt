package com.mohamed.azkorallah.presentation.quran.quran_search.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.domain.model.quran.QuranAya
import com.mohamed.azkorallah.presentation.common.ImageWithCenteredNumber

@Composable
fun QuranSearchCard(
    quranAya: QuranAya,
    onAyaClick: (pageNum: Int) -> Unit = {},
) {

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .shadow(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(16.dp),
                    clip = false
                )
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(16.dp)
                )
                .clickable {
                    onAyaClick(quranAya.page)
                }
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = colorResource(R.color.light_brown),
                            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                        )
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ImageWithCenteredNumber(quranAya.soraNum.toString())

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = quranAya.soraName,
                        fontSize = 26.sp,
                        fontFamily = FontFamily(Font(R.font.decotype))
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = quranAya.ayaText,
                    fontSize = 26.sp,
                    lineHeight = 38.sp,
                    fontFamily = FontFamily(Font(R.font.quran_write)),
                    modifier = Modifier.padding(16.dp)
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .padding(horizontal = 20.dp, vertical = 10.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = quranAya.jozzName,
                            fontSize = 20.sp,
                            fontFamily = FontFamily(Font(R.font.quran_mid)),
                            color = colorResource(R.color.dark_brown)
                        )

                        Text(
                            text = "الآية  ${quranAya.ayaNum}",
                            fontSize = 20.sp,
                            fontFamily = FontFamily(Font(R.font.quran_mid)),
                            color = colorResource(R.color.dark_brown)
                        )

                    }
                }


            }
        }

    }

}

@Preview(showBackground = true)
@Composable
private fun PreviewQuranSearchCard() {
//    QuranSearchCard(
//        QuranAya(
//            ""
//        )
//    )
}