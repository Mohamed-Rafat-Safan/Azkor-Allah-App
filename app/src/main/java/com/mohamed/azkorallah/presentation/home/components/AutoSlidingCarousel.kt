package com.mohamed.azkorallah.presentation.home.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.ui.theme.DarkGreen
import com.mohamed.azkorallah.ui.theme.TransparentGreen
import kotlinx.coroutines.delay


@Composable
fun AutoSlidingCarousel(
    modifier: Modifier = Modifier,
    slideDuration: Long = 3000L,
) {
    var currentIndex by remember { mutableStateOf(0) }
    val images = listOf(
        R.drawable.mosquee1,
        R.drawable.img_quran1,
        R.drawable.doaa4,
        R.drawable.img_quran2,
        R.drawable.mosquee4,
    )

    LaunchedEffect(Unit) {
        while (true) {
            delay(slideDuration)
            currentIndex = (currentIndex + 1) % images.size
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(180.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Image(
                painter = painterResource(images[currentIndex]),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            )

        }

        Spacer(modifier = Modifier.height(10.dp))

        // Indicators
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier
        ) {
            repeat(5) { index ->
                val size by animateDpAsState(targetValue = if (currentIndex % 5 == index) 8.dp else 6.dp)
                Box(
                    modifier = Modifier
                        .padding(8.dp)
                        .size(size)
                        .clip(CircleShape)
                        .background(
                            if (currentIndex % 5 == index)
                                DarkGreen
                            else
                                TransparentGreen
                        )

                )
            }
        }


    }

}

