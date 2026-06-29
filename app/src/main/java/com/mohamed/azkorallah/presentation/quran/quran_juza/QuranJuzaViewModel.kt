package com.mohamed.azkorallah.presentation.quran.quran_juza

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mohamed.azkorallah.domain.repository.QuranRepository
import com.mohamed.azkorallah.presentation.quran.quran_juza.QuranJuzaUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuranJuzaViewModel @Inject constructor(
    private val quranRepository: QuranRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuranJuzaUiState())
    val uiState = _uiState.asStateFlow()

    init {
        getAllJoza()
    }


    private fun getAllJoza() {
        viewModelScope.launch {
            try {
                _uiState.update { it.copy(isLoading = true) }

                val jozos = quranRepository.getAllQuranJoza()

                _uiState.update {
                    it.copy(
                        jozaList = jozos,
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