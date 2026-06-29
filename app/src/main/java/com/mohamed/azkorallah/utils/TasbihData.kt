package com.mohamed.azkorallah.utils

import com.mohamed.azkorallah.data.data_sources.local.entity.TasbihEntity


val listTasbihData = listOf<TasbihEntity>(
    TasbihEntity(
        tasbih = "سبحان الله",
        description = "",
        count = 33,
        completedNum = 0
    ),
    TasbihEntity(
        tasbih = "الحمد الله",
        description = "",
        count = 33,
        completedNum = 0,
    ),
    TasbihEntity(
        tasbih = "الله أكبر",
        description = "بعد ما تقال سبحان الله والحمد والله اكبر هيكون 99 بعده قل (لا اله الا الله وحده لا شريك له الملك وله الحمد وهو علي كل شئ قدير لكي تقفلها 100)",
        count = 33,
        completedNum = 0,
    )
)