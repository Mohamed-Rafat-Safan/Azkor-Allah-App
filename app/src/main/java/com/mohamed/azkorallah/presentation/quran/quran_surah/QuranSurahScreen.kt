package com.mohamed.azkorallah.presentation.quran.quran_surah

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mohamed.azkorallah.presentation.quran.quran_surah.components.SurahCard

@Composable
fun QuranSurahScreen(
    viewModel: QuranSurahViewModel = hiltViewModel(),
    onSurahClick: (pageNum: Int) -> Unit = {},
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(state.surahList) { surahs ->
                SurahCard(quranSora = surahs) { pageNum ->
                    onSurahClick(pageNum)
                }
            }
        }

//        if (state.isLoading) {
//            CircularProgressIndicator(
//                modifier = Modifier
//                    .align(Alignment.Center)
//            )
//        }

        state.error?.let { errorMessage ->
            Text(
                text = errorMessage,
                color = Color.Red,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(16.dp)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun PreviewQuranSurahScreen() {
    QuranSurahScreen()

}