package com.mohamed.azkorallah.data.data_sources.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.mohamed.azkorallah.utils.Constant.QURAN_TABLE


@Entity(tableName = QURAN_TABLE)
data class QuranEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val jozz_num: Int,
    val jozz_name_ar: String,
    val sora_num: Int,
    val sora_name_en: String,
    val sora_name_ar: String,
    val sora_type: String,
    val page: Int,
    val line_start: Int,
    val line_end: Int,
    val aya_num: Int,
    val aya_text: String,
    val aya_text_emlaey: String
)
/*
CREATE TABLE quran_new (
id INTEGER NOT NULL,
jozz_num INTEGER NOT NULL,
jozz_name_ar TEXT,
sora_num INTEGER NOT NULL,
sora_name_en TEXT NOT NULL,
sora_name_ar TEXT NOT NULL,
sora_type TEXT NOT NULL,
page INTEGER NOT NULL,
line_start INTEGER NOT NULL,
line_end INTEGER NOT NULL,
aya_num INTEGER NOT NULL,
aya_text TEXT NOT NULL,
aya_text_emlaey TEXT NOT NULL
);
*/