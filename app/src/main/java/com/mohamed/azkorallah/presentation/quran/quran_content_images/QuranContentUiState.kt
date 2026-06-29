package com.mohamed.azkorallah.presentation.quran.quran_content_images

import com.mohamed.azkorallah.domain.model.quran.QuranPageData

data class QuranContentUiState(
    val quranPageData: QuranPageData = QuranPageData(),
    val isLoading: Boolean = false,
    val error: String? = null
)