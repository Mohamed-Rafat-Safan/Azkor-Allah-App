package com.mohamed.azkorallah.domain.model.prayer_times

import com.batoulapps.adhan2.Prayer
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
data class NextPrayer(
    val name: Prayer,
    val time: Instant?,
)
