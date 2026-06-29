package com.mohamed.azkorallah.presentation.quran.quran_content_images

import android.widget.ImageView
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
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
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter.Companion.tint
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.domain.model.quran.QuranPagesManager
import com.mohamed.azkorallah.presentation.common.HideNavigationBarOnly
import com.mohamed.azkorallah.presentation.common.MyToolbar
import com.mohamed.azkorallah.presentation.common.navigation_drawer.DrawerContent
import kotlinx.coroutines.launch


@Composable
fun QuranContentScreen(
    pageNum: Int,
    moveToSearch: () -> Unit,
    moveToQuranScreen: (Int) -> Unit,
    moveToMark: (pageNum: Int) -> Unit,
    viewModel: QuranContentViewModel = hiltViewModel(),
) {
    val context = LocalContext.current

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    // state of HorizontalPager
    val pagerState = rememberPagerState(
        initialPage = pageNum - 1,
        pageCount = { 604 }
    )


    // get data from viewModel when user move page
    LaunchedEffect(pagerState) {
        snapshotFlow {  // عشان نستنى المستخدم يخلص سحب، وبعد ما الصفحة تستقر نجيب الداتا.
            Pair(
                pagerState.currentPage,
                pagerState.currentPageOffsetFraction
            )
        }.collect { (page, offset) ->
            if (offset == 0f) {  // ده يعني إن السحب خلص والصفحة وقفت.
                viewModel.getOneQuranPage(page + 1)
            }
        }
    }

    //Remember Clicked index state
    var selectedItemIndex by rememberSaveable {
        mutableStateOf(0)
    }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // Allow swipe gestures to close the drawer and not allow to open it
    var gesturesEnabled by remember { mutableStateOf(false) }
    LaunchedEffect(drawerState.isOpen) {
        gesturesEnabled = drawerState.isOpen
    }

    HideNavigationBarOnly()  // there is no navigation bar in this screen

    BackHandler(enabled = drawerState.isOpen) { // there close drawer when back pressed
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
                        moveToQuranScreen(index - 1)  // because first item in drawer not found in tab
                    }

                    // in case click on (move to mark)
                    if (index == 0) {
                        moveToMark(viewModel.bookmarkPage.value)
                    }

                    scope.launch { drawerState.close() }
                }
            )
        },
        gesturesEnabled = gesturesEnabled, // Not allow swipe gestures to close the drawer
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                MyToolbar(
                    titleContent = {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center,
                        ) {

                            Image(
                                painter = if ((pagerState.currentPage + 1) % 2 == 0) {
                                    painterResource(R.drawable.quran_open_left)
                                } else {
                                    painterResource(R.drawable.quran_open_right)
                                },
                                contentDescription = "Quran",
                                modifier = Modifier.size(40.dp),
                                colorFilter = tint(colorResource(R.color.white))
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
                    showBookmark = true,
                    isBookmarked = pagerState.currentPage + 1 == viewModel.bookmarkPage.value,
                    onBookmarkClick = {
                        viewModel.setBookmark(pagerState.currentPage + 1)
                    }

                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colorResource(R.color.main_background))
                    .padding(innerPadding)
            ) {

                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight()
                            .padding(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "سورة ${state.quranPageData.soraName}",
                                fontFamily = FontFamily(Font(R.font.quran_bold)),
                                fontSize = 20.sp,
                                color = colorResource(R.color.dark_brown),
                                textAlign = TextAlign.End
                            )

                            Text(
                                text = (pagerState.currentPage + 1).toString(),
                                fontFamily = FontFamily(Font(R.font.quran_mid)), fontSize = 20.sp,
                                color = colorResource(R.color.dark_brown),
                                fontWeight = FontWeight.Bold,
                            )

                            Text(
                                text = state.quranPageData.jozaName,
                                fontFamily = FontFamily(Font(R.font.quran_bold)),
                                fontSize = 20.sp,
                                color = colorResource(R.color.dark_brown),
                            )
                        }
                    }

                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.fillMaxSize(),
                    ) { pageIndex ->

                        val drawable = remember(pageIndex) {
                            QuranPagesManager.getQuranImageByPageNumber(context, pageIndex + 1)
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(colorResource(R.color.main_background)),
                            contentAlignment = Alignment.Center
                        ) {

                            AndroidView(
                                factory = { context ->
                                    ImageView(context).apply {
                                        setImageDrawable(drawable)
                                        scaleType = ImageView.ScaleType.FIT_XY
                                    }
                                },
                                update = { imageView ->
                                    imageView.setImageDrawable(drawable)
                                },
                                modifier = Modifier.fillMaxSize()
                            )

                        }
                    }

                }

            }
        }
    }
}

