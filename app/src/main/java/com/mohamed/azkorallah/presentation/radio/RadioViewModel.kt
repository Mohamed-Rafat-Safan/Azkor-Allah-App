package com.mohamed.azkorallah.presentation.radio

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mohamed.azkorallah.data.data_sources.remote.dto.Radio
import com.mohamed.azkorallah.domain.repository.RadioRepository
import com.mohamed.azkorallah.utils.ResponseResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RadioViewModel @Inject constructor(
    private val repository: RadioRepository
) : ViewModel() {


    private val _radiosState = MutableStateFlow<ResponseResult<List<Radio>>>(ResponseResult.Loading)
    val radiosState = _radiosState.asStateFlow()

    private val _searchText = MutableStateFlow("")
    val searchText = _searchText.asStateFlow()


    init {
        getRadios()
    }

    fun getRadios() {
        viewModelScope.launch {
            _radiosState.update { ResponseResult.Loading }

            try {
                _radiosState.update {
                    ResponseResult.Success(repository.getAllRadios())
                }
            } catch (e: Exception) {
                _radiosState.update {
                    ResponseResult.Error(e.message)
                }
            }
        }
    }

//
//    fun getRadioById(id: Int): Radio {
//        val radios = (_radiosState.value as ResponseResult.Success).data
//
//        return radios.find { it.id == id }!!
//    }


    fun onSearchChange(text: String) {
        _searchText.value = text
    }

}