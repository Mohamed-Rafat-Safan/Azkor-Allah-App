package com.mohamed.azkorallah.presentation.quran.quran_pages

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mohamed.azkorallah.presentation.quran.quran_pages.components.PagesCard

@Composable
fun QuranPagesScreen(
    quranPagesViewModel: QuranPagesViewModel = hiltViewModel(),
    onClickPage: (pageNum: Int) -> Unit = {},
) {
    val state by quranPagesViewModel.uiState.collectAsStateWithLifecycle()


    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(state.pagesList) { quranPage ->
            PagesCard(quranPage) { pageNum ->
                onClickPage(pageNum)
            }
        }
    }

}


@Preview(showBackground = true)
@Composable
private fun PreviewQuranSurahScreen() {
    QuranPagesScreen()
}