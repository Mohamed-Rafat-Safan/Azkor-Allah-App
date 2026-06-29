package com.mohamed.azkorallah.data.repository

import com.mohamed.azkorallah.data.data_sources.remote.api.RadioApi
import com.mohamed.azkorallah.data.data_sources.remote.dto.Radio
import com.mohamed.azkorallah.domain.repository.RadioRepository

class RadioRepositoryImpl(
    private val api: RadioApi
) : RadioRepository {
    override suspend fun getAllRadios(): List<Radio> {
        return api.getRadios().radios
    }
}