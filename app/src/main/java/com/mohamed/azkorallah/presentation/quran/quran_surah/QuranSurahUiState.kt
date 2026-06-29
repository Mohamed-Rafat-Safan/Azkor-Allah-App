package com.mohamed.azkorallah.presentation.quran.quran_surah

import com.mohamed.azkorallah.domain.model.quran.QuranSora

data class QuranSurahUiState(
    val surahList: List<QuranSora> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
