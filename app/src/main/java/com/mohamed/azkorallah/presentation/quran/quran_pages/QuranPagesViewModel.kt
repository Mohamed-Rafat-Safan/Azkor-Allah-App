package com.mohamed.azkorallah.presentation.quran.quran_pages

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mohamed.azkorallah.domain.repository.QuranRepository
import com.mohamed.azkorallah.presentation.quran.quran_pages.QuranPagesUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuranPagesViewModel @Inject constructor(
    private val quranRepository: QuranRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuranPagesUiState())
    val uiState = _uiState.asStateFlow()

    init {
        getAllQuranPages()
    }


    private fun getAllQuranPages() {
        viewModelScope.launch {
            try {
                _uiState.update { it.copy(isLoading = true) }

                val pages = quranRepository.getAllQuranPages()

                _uiState.update {
                    it.copy(
                        pagesList = pages,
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
