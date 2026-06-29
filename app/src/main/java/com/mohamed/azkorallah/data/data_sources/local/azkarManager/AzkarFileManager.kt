package com.mohamed.azkorallah.data.data_sources.local.azkarManager

import android.content.Context
import com.mohamed.azkorallah.domain.model.azkar.AzkarCategory
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class AzkarFileManager(private val context: Context) {

    fun loadAzkarFromAssets(): List<AzkarCategory> {
        val jsonString = context.assets
            .open("azkar/azkar.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<AzkarCategory>>() {}.type
        return Gson().fromJson(jsonString, type)
    }

}