package com.mohamed.azkorallah.presentation.tasbih

import androidx.compose.foundation.background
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.presentation.tasbih.components.NavNextButton
import com.mohamed.azkorallah.presentation.tasbih.components.NavPreviousButton
import com.mohamed.azkorallah.presentation.tasbih.components.TasbihButton
import com.mohamed.azkorallah.presentation.tasbih.components.TasbihContentCard
import com.mohamed.azkorallah.ui.theme.DarkGreen
import com.mohamed.azkorallah.ui.theme.MainBackground
import kotlinx.coroutines.launch

@Composable
fun TasbihContentScreen(
    tasbihId: Int,
    viewModel: TasbihViewModel = hiltViewModel(),
    onBackClick: () -> Unit,
) {

    val allTasbih by viewModel.allTasbihState.collectAsStateWithLifecycle()


    // state of HorizontalPager
    val pagerState = rememberPagerState(
        initialPage = tasbihId - 1,
        pageCount = { allTasbih.size }
    )

    val scope = rememberCoroutineScope()


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBackground)
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "التسبيح",
                        fontSize = 22.sp,
                        fontFamily = FontFamily(Font(R.font.medium)),
                        color = DarkGreen
                    )

                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Black
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

//                tasbih?.let {
//                    TasbihContentCard(
//                        tasbihEntity = it
//                    )
//                }


                HorizontalPager(
                    modifier = Modifier.fillMaxWidth(),
                    state = pagerState,
                    userScrollEnabled = false
                ) { page ->
                    val tasbih = allTasbih[page]

                    TasbihContentCard(
                        tasbihEntity = tasbih
                    )
                }

            }

            Spacer(modifier = Modifier.weight(1f))

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    val currentTasbih = allTasbih.getOrNull(pagerState.currentPage)

                    currentTasbih?.let { tasbih ->

                        TasbihButton(
                            count = tasbih.count,
                            completedNum = tasbih.completedNum,
                            onCountClicked = {

                                if (tasbih.completedNum < tasbih.count || tasbih.count == 0) {
                                    viewModel.incrementTasbihCompletedNum(tasbih.id)
                                }

                                viewModel.playClickSound()
                            }
                        )
                    }


                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconButton(onClick = {
                            viewModel.resetTasbihCompletedNum(pagerState.currentPage + 1)
                            viewModel.playClickSound()
                        }) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = null,
                                tint = Color.Gray
                            )
                        }

                        TextButton(
                            onClick = {
                                viewModel.resetTasbihCompletedNum(pagerState.currentPage + 1)
                                viewModel.playClickSound()
                            }
                        ) {
                            Text(
                                text = "اعادة تعيين العداد",
                                color = Color.Gray,
                                fontSize = 16.sp,
                                fontFamily = FontFamily(Font(R.font.rubik_regular))
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 26.dp),
                contentAlignment = Alignment.Center,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // previous button
                    NavPreviousButton(
                        text = "السابق",
                        onClick = {
                            viewModel.playClickSound()

                            scope.launch {
                                if (pagerState.currentPage > 0) {
                                    pagerState.animateScrollToPage(
                                        pagerState.currentPage - 1
                                    )
                                }
                            }
                        }
                    )

                    // next button
                    NavNextButton(
                        text = "التالي",
                        onClick = {
                            viewModel.playClickSound()

                            scope.launch {
                                if (pagerState.currentPage < allTasbih.lastIndex) {
                                    pagerState.animateScrollToPage(
                                        pagerState.currentPage + 1
                                    )
                                }
                            }
                        }
                    )
                }
            }
        }
    }

}