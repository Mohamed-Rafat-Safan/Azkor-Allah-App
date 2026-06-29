package com.mohamed.azkorallah.presentation.quran.quran_search

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.presentation.quran.quran_search.components.QuranSearchBar
import com.mohamed.azkorallah.presentation.quran.quran_search.components.QuranSearchCard

@Composable
fun QuranSearchScreen(
    quranSearchViewModel: QuranSearchViewModel = hiltViewModel(),
    onAyaClick: (pageNum: Int) -> Unit,
    onBackClick: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    val state by quranSearchViewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.main_background))
            .statusBarsPadding()
    ) {

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            QuranSearchBar(
                modifier = Modifier.weight(1f),
                query = searchQuery,
                onQueryChanged = {
                    searchQuery = it

                    if (it.isBlank()) {
                        quranSearchViewModel.clearSearch()
                    } else {
                        quranSearchViewModel.getAyaBySubText(it)
                    }
                }
            )

            Spacer(modifier = Modifier.width(4.dp))

            IconButton(
                onClick = onBackClick,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Black
                )
            }
        }




        if (searchQuery.isBlank() || state.ayatList.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.surah),
                    contentDescription = null,
                    modifier = Modifier.size(200.dp),
                    alpha = 0.1f,
                    colorFilter = ColorFilter.tint(colorResource(R.color.brown))
                )
            }
            return
        }

        // loading state
        if (state.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            return
        }


        // error state
        state.error?.let { errorMsg ->
            Text(
                text = errorMsg,
                color = Color.Red,
                modifier = Modifier.padding(16.dp)
            )
            return
        }


        LazyColumn {
            items(state.ayatList) { quranAya ->
                QuranSearchCard(quranAya) { pageNum ->
                    onAyaClick(pageNum)
                }
            }
        }
    }

}
