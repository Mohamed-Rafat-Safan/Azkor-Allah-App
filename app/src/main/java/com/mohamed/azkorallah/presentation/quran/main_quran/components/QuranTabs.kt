package com.mohamed.azkorallah.presentation.quran.main_quran.components

import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.azkorallah.R

@Composable
fun QuranTabs(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    val tabs = stringArrayResource(R.array.arrayQuranTab)

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            edgePadding = 0.dp,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = colorResource(R.color.dark_brown),
                    height = 2.dp
                )
            },
            containerColor = Color.Transparent,
            contentColor = Color.Black,
            divider = {}, // Remove the divider
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { onTabSelected(index) },
                    selectedContentColor = colorResource(R.color.dark_brown), // selected item
                    unselectedContentColor = colorResource(R.color.dark_gray), // not selected item
                    text = {
                        Text(
                            text = title,
                            fontSize = 18.sp,
                            fontWeight = if (selectedTab == index) FontWeight.Black else FontWeight.Bold,
                            fontFamily = FontFamily(Font(R.font.medium)),
                        )
                    }
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun PreviewQuranTabs() {
    QuranTabs(0) { }
}