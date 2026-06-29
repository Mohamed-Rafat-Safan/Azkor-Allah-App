package com.mohamed.azkorallah.utils

sealed interface ResponseResult<out T> {
    object Loading : ResponseResult<Nothing>

    data class Success<T>(val data: T) : ResponseResult<T>

    data class Error(val message: String? = null) : ResponseResult<Nothing>
}