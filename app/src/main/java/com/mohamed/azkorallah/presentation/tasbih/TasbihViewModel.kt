package com.mohamed.azkorallah.presentation.tasbih

import android.content.Context
import android.media.MediaPlayer
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.data.data_sources.local.entity.TasbihEntity
import com.mohamed.azkorallah.domain.repository.TasbihRepository
import com.mohamed.azkorallah.utils.listTasbihData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TasbihViewModel @Inject constructor(
    private val context: Context,
    private val tasbihRepository: TasbihRepository
) : ViewModel() {
    private val _searchText = MutableStateFlow("")
    val searchText = _searchText.asStateFlow()

    private val _allTasbihState = MutableStateFlow<List<TasbihEntity>>(emptyList())
    val allTasbihState = _allTasbihState.asStateFlow()

    private val _tasbihState = MutableStateFlow<TasbihEntity?>(null)
    val tasbihState = _tasbihState.asStateFlow()

    init {
        getAllTasbih()
    }

    fun onSearchChange(text: String) {
        _searchText.value = text
    }

    fun upsertTasbih(tasbih: TasbihEntity) {
        viewModelScope.launch {
            tasbihRepository.upsertTasbih(tasbih)
        }
    }

    fun getAllTasbih() {
        viewModelScope.launch {
            tasbihRepository.getAllTasbih().collect { tasbihList ->
                if (tasbihList.isEmpty()) {
                    insertFixedData()
                }
                _allTasbihState.update { tasbihList }
            }
        }
    }

    fun getTasbihById(id: Int) {
        viewModelScope.launch {
            tasbihRepository.getTasbihById(id).collect { tasbih ->
                _tasbihState.update { tasbih }
            }
        }
    }

    fun incrementTasbihCompletedNum(id: Int) {
        viewModelScope.launch {
            tasbihRepository.incrementTasbihCompletedNum(id)
        }
    }

    fun resetTasbihCompletedNum(id: Int) {
        viewModelScope.launch {
            tasbihRepository.resetTasbihCompletedNum(id)
        }
    }

    fun deleteTasbih(id: Int) {
        viewModelScope.launch {
            tasbihRepository.deleteTasbih(id)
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

    private fun insertFixedData() {
        if (_allTasbihState.value.isNotEmpty()) return

        viewModelScope.launch {
            listTasbihData.forEach {
                tasbihRepository.upsertTasbih(it)
            }
        }
    }

}


