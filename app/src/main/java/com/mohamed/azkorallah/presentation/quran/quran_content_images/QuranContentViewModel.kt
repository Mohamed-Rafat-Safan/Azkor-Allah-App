package com.mohamed.azkorallah.presentation.quran.quran_content_images

import android.content.Context
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.core.content.edit
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mohamed.azkorallah.domain.repository.QuranRepository
import com.mohamed.azkorallah.utils.Constant.SAVES_PAGE_MARK
import com.mohamed.azkorallah.utils.Constant.SHARED_PREFERENCES
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuranContentViewModel @Inject constructor(
    private val quranRepository: QuranRepository,
    private val context: Context,
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuranContentUiState())
    val uiState: StateFlow<QuranContentUiState> = _uiState.asStateFlow()


    private val prefs = context.getSharedPreferences(SHARED_PREFERENCES, Context.MODE_PRIVATE)
    private val _bookmarkPage = mutableStateOf(prefs.getInt(SAVES_PAGE_MARK, 1))
    val bookmarkPage: State<Int> = _bookmarkPage

    fun getOneQuranPage(pageNum: Int) {
        viewModelScope.launch {

            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                val result = quranRepository.getOneQuranPage(pageNum)

                _uiState.update {
                    it.copy(
                        quranPageData = result,
                        isLoading = false,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "An unexpected error occurred."
                    )
                }
            }
        }
    }


    fun setBookmark(page: Int) {
        prefs.edit { putInt(SAVES_PAGE_MARK, page) }
        _bookmarkPage.value = page
    }

}