package com.mohamed.azkorallah.presentation.quran.quran_search

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mohamed.azkorallah.domain.repository.QuranRepository
import com.mohamed.azkorallah.presentation.quran.quran_search.QuranSearchUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuranSearchViewModel @Inject constructor(
    private val quranRepository: QuranRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuranSearchUiState())
    val uiState = _uiState.asStateFlow()

    fun getAyaBySubText(query: String) {

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            try {
                val result = quranRepository.getAyaBySubText(query)

                _uiState.update {
                    it.copy(
                        ayatList = result,
                        isLoading = false,
                        error = null
                    )
                }

            } catch (e: Exception) {
                Log.e("searchAya", "searchAya: ${e.message}")

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "حدث خطأ غير متوقع"
                    )
                }
            }
        }
    }

    fun clearSearch() {
        _uiState.update {
            it.copy(
                ayatList = emptyList(),
                isLoading = false,
                error = null
            )
        }
    }
}
