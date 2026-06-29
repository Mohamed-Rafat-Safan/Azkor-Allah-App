package com.mohamed.azkorallah.presentation.quran.quran_juza

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mohamed.azkorallah.presentation.quran.quran_juza.components.JuzaCard

@Composable
fun QuranJuzaScreen(
    quranJuzaViewModel: QuranJuzaViewModel = hiltViewModel(),
    onJuzaClick: (Int) -> Unit = {},
) {
    val state by quranJuzaViewModel.uiState.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(state.jozaList) { juza ->
            JuzaCard(
                juza
            ) { pageNum ->
                onJuzaClick(pageNum)
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewQuranSurahScreen() {
    QuranJuzaScreen()
}