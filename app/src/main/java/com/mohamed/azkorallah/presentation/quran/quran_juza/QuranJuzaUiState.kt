package com.mohamed.azkorallah.presentation.quran.quran_juza

import com.mohamed.azkorallah.domain.model.quran.QuranJoza

data class QuranJuzaUiState(
    val jozaList: List<QuranJoza> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
)
