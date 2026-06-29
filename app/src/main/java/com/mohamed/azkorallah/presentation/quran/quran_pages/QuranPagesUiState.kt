package com.mohamed.azkorallah.presentation.quran.quran_pages

import com.mohamed.azkorallah.domain.model.quran.QuranPage

data class QuranPagesUiState(
    val pagesList: List<QuranPage> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
)
