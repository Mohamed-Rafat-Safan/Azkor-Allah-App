package com.mohamed.azkorallah.presentation.quran.quran_surah

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mohamed.azkorallah.domain.repository.QuranRepository
import com.mohamed.azkorallah.presentation.quran.quran_surah.QuranSurahUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuranSurahViewModel @Inject constructor(
    private val quranRepository: QuranRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuranSurahUiState())
    val uiState = _uiState.asStateFlow()

    init {
        getAllSoras()
    }

    private fun getAllSoras() {
        viewModelScope.launch {
            try {
                _uiState.update { it.copy(isLoading = true) }

                val soras = quranRepository.getAllQuranSoras()

                _uiState.update {
                    it.copy(
                        surahList = soras,
                        isLoading = false,
                        error = null
                    )
                }

            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown Error"
                    )
                }
            }
        }
    }
}
