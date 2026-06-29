package com.mohamed.azkorallah.presentation.quran.quran_search

import com.mohamed.azkorallah.domain.model.quran.QuranAya

data class QuranSearchUiState(
    val ayatList: List<QuranAya> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

