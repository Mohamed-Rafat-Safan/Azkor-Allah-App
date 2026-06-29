package com.mohamed.azkorallah.data.data_sources.remote.api

import com.mohamed.azkorallah.data.data_sources.remote.dto.RadioResponse
import retrofit2.http.GET

interface RadioApi {
    @GET("radio.json")
    suspend fun getRadios(): RadioResponse
}