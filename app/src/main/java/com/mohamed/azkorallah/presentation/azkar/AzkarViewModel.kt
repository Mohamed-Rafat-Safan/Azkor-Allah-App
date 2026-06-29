package com.mohamed.azkorallah.presentation.azkar

import android.content.Context
import android.media.MediaPlayer
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.domain.model.azkar.AzkarCategory
import com.mohamed.azkorallah.domain.model.azkar.Zekr
import com.mohamed.azkorallah.domain.repository.AzkarRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AzkarViewModel @Inject constructor(
    private val azkarRepository: AzkarRepository,
    private val context: Context
) : ViewModel() {
    private val _azkarCategoryState = MutableStateFlow<List<AzkarCategory>>(emptyList())
    val azkarCategoryState = _azkarCategoryState.asStateFlow()

    private val _azkarState = MutableStateFlow<List<Zekr>>(emptyList())
    val azkarState = _azkarState.asStateFlow()

    private val _searchText = MutableStateFlow("")
    val searchText = _searchText.asStateFlow()


    init {
        getAllCategories()
    }


    fun onSearchChange(text: String) {
        _searchText.value = text
    }

    fun getAllCategories() {
        viewModelScope.launch {
            _azkarCategoryState.update { azkarRepository.getAllAzkar() }
        }
    }

    fun getAzkarByCategory(category: String) {
        viewModelScope.launch {
            _azkarState.update { azkarRepository.getAzkarByCategory(category) }
        }
    }


    fun playClickSound() {
        var mediaPlayer = MediaPlayer()
        if (mediaPlayer.isPlaying) {
            mediaPlayer.pause()
            mediaPlayer.stop()
            mediaPlayer.seekTo(0)
        }
        mediaPlayer = MediaPlayer.create(context, R.raw.click)
        mediaPlayer.start()
    }
}