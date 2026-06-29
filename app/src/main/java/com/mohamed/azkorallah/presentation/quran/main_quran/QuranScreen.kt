package com.mohamed.azkorallah.presentation.quran.main_quran

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.presentation.common.HideNavigationBarOnly
import com.mohamed.azkorallah.presentation.common.MyToolbar
import com.mohamed.azkorallah.presentation.common.navigation_drawer.DrawerContent
import com.mohamed.azkorallah.presentation.quran.main_quran.components.QuranTabs
import com.mohamed.azkorallah.presentation.quran.quran_juza.QuranJuzaScreen
import com.mohamed.azkorallah.presentation.quran.quran_khatmduaa.QuranKhatmDuaaScreen
import com.mohamed.azkorallah.presentation.quran.quran_pages.QuranPagesScreen
import com.mohamed.azkorallah.presentation.quran.quran_surah.QuranSurahScreen
import com.mohamed.azkorallah.utils.Constant.SAVES_PAGE_MARK
import com.mohamed.azkorallah.utils.Constant.SHARED_PREFERENCES
import kotlinx.coroutines.launch

@Composable
fun QuranScreen(
    modifier: Modifier = Modifier,
    moveToSearch: () -> Unit,
    moveToMark: (pageNum: Int) -> Unit,
    moveToQuranContent: (pageNum: Int) -> Unit,
    tabIndex: Int = 0,
) {
    val prefs = LocalContext.current.getSharedPreferences(SHARED_PREFERENCES, Context.MODE_PRIVATE)
    val savedPageMark = prefs.getInt(SAVES_PAGE_MARK, 1)

    var selectedTabIndex by remember { mutableStateOf(tabIndex) }

    //Remember Clicked index state
    var selectedItemIndex by rememberSaveable {
        mutableStateOf(0)
    }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    HideNavigationBarOnly()

    BackHandler(enabled = drawerState.isOpen) {
        scope.launch { drawerState.close() }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerContent(
                selectedDrawer = selectedItemIndex,
                onItemSelected = { index ->
                    selectedItemIndex = index // update index of drawer

                    if (index in listOf(1, 2, 3, 4)) {
                        selectedTabIndex = index - 1 // because first item in drawer not found in tab
                    }

                    if (index == 0) {
                        moveToMark(savedPageMark)
                    }

                    scope.launch { drawerState.close() }
                }
            )
        },
        gesturesEnabled = true
    ) {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            topBar = {
                MyToolbar(
                    titleContent = {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(R.string.quran),
                                fontFamily = FontFamily(Font(R.font.light)),
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.white)
                            )
                        }
                    },
                    navigationIconClick = {
                        IconButton(onClick = {
                            scope.launch {
                                drawerState.apply {
                                    if (isClosed) open() else close()
                                }
                            }
                        }) {
                            Icon(  //Show Menu Icon on TopBar
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Menu",
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    },
                    moveToSearch = {
                        moveToSearch()
                    },
                    showBookmark = false
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colorResource(R.color.main_background))
                    .padding(innerPadding)
            ) {
                Spacer(modifier = Modifier.height(10.dp))

                QuranTabs(
                    selectedTab = selectedTabIndex,
                    onTabSelected = { selectedTabIndex = it }
                )

                Spacer(modifier = Modifier.height(20.dp))

                when (selectedTabIndex) {
                    0 -> QuranSurahScreen() { pageNum ->
                        moveToQuranContent(pageNum)
                    }

                    1 -> QuranJuzaScreen() { pageNum ->
                        moveToQuranContent(pageNum)
                    }

                    2 -> QuranPagesScreen() { pageNum ->
                        moveToQuranContent(pageNum)
                    }

                    3 -> QuranKhatmDuaaScreen()
                }

            }
        }
    }


}