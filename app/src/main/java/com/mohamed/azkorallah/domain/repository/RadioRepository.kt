package com.mohamed.azkorallah.domain.repository

import com.mohamed.azkorallah.data.data_sources.remote.dto.Radio

interface RadioRepository {
    suspend fun getAllRadios(): List<Radio>
}