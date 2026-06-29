package com.mohamed.azkorallah.presentation.radio

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeDown
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.ProgressiveMediaSource
import coil.compose.AsyncImage
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.presentation.radio.components.CustomSliderVolume
import com.mohamed.azkorallah.ui.theme.DarkGreen
import com.mohamed.azkorallah.ui.theme.MainBackground
import com.mohamed.azkorallah.ui.theme.PrimaryGreen
import com.mohamed.azkorallah.utils.ResponseResult
import kotlinx.coroutines.delay


@androidx.annotation.OptIn(UnstableApi::class)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RadioContentScreen(
    radioId: Int,
    onBackClick: () -> Unit,
    viewModel: RadioViewModel = hiltViewModel()
) {
    val radiosState by viewModel.radiosState.collectAsStateWithLifecycle()
    val radio = (radiosState as? ResponseResult.Success)?.data?.find { it.id == radioId }


    val context = LocalContext.current
    var isPlaying by remember { mutableStateOf(false) }
    var volume by remember { mutableStateOf(0.5f) }

    val baseProgress = 0.9f       // constant 90%
    val liveAmplitude = 0.1f      // last 10% is move
    var progress by remember { mutableStateOf(baseProgress) }

    // timer counter
    var currentSeconds by remember { mutableStateOf(0) }
    val totalSeconds = 300 // مثلا 5 دقايق

    val player = remember { ExoPlayer.Builder(context).build() }

    LaunchedEffect(Unit) {
        player.volume = volume
    }

    LaunchedEffect(isPlaying) {
        if (isPlaying) {
            while (isPlaying) {
                // حركة التذبذب للـ progress
                val liveProgress =
                    (kotlin.math.sin(System.currentTimeMillis() / 300.0) * liveAmplitude / 2 + liveAmplitude / 2).toFloat()
                progress = baseProgress + liveProgress

                // update counter
                currentSeconds++
                if (currentSeconds >= totalSeconds) currentSeconds = 0

                delay(1000)
            }
        } else {
            progress = baseProgress
        }
    }

    // convert seconds to minutes
    val minutes = currentSeconds / 60
    val seconds = currentSeconds % 60
    val timeText = String.format("%02d:%02d", minutes, seconds)


    DisposableEffect(Unit) {
        onDispose {
            player.release()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBackground)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 10.dp),
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "الراديو",
                fontSize = 22.sp,
                fontFamily = FontFamily(Font(R.font.medium)),
                color = DarkGreen
            )

            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))


        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "البث المباشر الأن...",
                fontSize = 22.sp,
                color = Color(0xFF0E3B1D),
                fontFamily = FontFamily(Font(R.font.medium))
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                shape = RoundedCornerShape(32.dp),
                modifier = Modifier
                    .padding(horizontal = 10.dp)
                    .fillMaxWidth(),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                ) {

                    // 🔹 Top Green Area
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0xFF0A2E14),
                                        Color(0xFF124A24)
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Image(
                            painter = painterResource(R.drawable.mosque1),
                            contentDescription = null,
                            contentScale = ContentScale.FillWidth,
                            colorFilter = ColorFilter.tint(Color(0x80266029)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomCenter)
                        )

                        when (val state = radiosState) {
                            is ResponseResult.Success -> {
                                val radio = state.data.find { it.id == radioId }

                                radio?.img?.let {
                                    AsyncImage(
                                        model = it ?: R.drawable.bg_radio,
                                        contentDescription = null,
                                        contentScale = ContentScale.FillBounds,
                                        placeholder = painterResource(R.drawable.bg_radio),
                                        error = painterResource(R.drawable.bg_radio),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(220.dp),
                                    )
                                }
                            }

                            else -> {}
                        }

                    }


                    Spacer(modifier = Modifier.height(20.dp))

                    // 🔹 Title
                    radio?.let {
                        Text(
                            text = it.name,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center,
                            fontSize = 20.sp,
                            color = Color.Black,
                            fontFamily = FontFamily(Font(R.font.rubik_medium))
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "تلاوات مباركة على مدار الساعة",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        fontSize = 14.sp,
                        color = Color.Gray,
                        fontFamily = FontFamily(Font(R.font.rubik_regular))
                    )

                    Spacer(modifier = Modifier.height(30.dp))

                    // 🔹 Progress bar
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(4.dp)
                                .clip(RoundedCornerShape(10.dp))
                        ) {
                            LinearProgressIndicator(
                                progress = progress,
                                modifier = Modifier
                                    .fillMaxSize(),
                                color = PrimaryGreen,
                                trackColor = Color.LightGray
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        // ⏱️ timer
                        Text(
                            text = timeText,
                            fontSize = 12.sp,
                            color = Color.Black
                        )
                    }


                    Spacer(modifier = Modifier.height(40.dp))

                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        IconButton(onClick = {}) {
                            Icon(
                                imageVector = Icons.Default.SkipNext,
                                contentDescription = "Next",
                                tint = Color.Gray,
                                modifier = Modifier.size(30.dp)
                            )
                        }

                        // ⏸ Play / Pause Button
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .background(Color(0xFF0E3B1D), shape = CircleShape)
                                .clickable {
                                    radio?.let { r ->
                                        if (isPlaying) {
                                            player.stop()
                                            player.clearMediaItems()
                                        } else {
                                            val dataSourceFactory = DefaultHttpDataSource.Factory()
                                                .setAllowCrossProtocolRedirects(true)

                                            val mediaSource =
                                                ProgressiveMediaSource.Factory(dataSourceFactory)
                                                    .createMediaSource(
                                                        MediaItem.fromUri(r.url)
                                                    )

                                            player.setMediaSource(mediaSource)
                                            player.prepare()
                                            player.playWhenReady = true
                                        }

                                        isPlaying = !isPlaying
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                contentDescription = "",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }

                        IconButton(onClick = {}) {
                            Icon(
                                imageVector = Icons.Default.SkipPrevious,
                                contentDescription = "Previous",
                                tint = Color.Gray,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }


                    Spacer(modifier = Modifier.height(40.dp))

                    // 🔹 Volume
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .background(
                                Color(0xFFF1F1F1),
                                shape = RoundedCornerShape(50)
                            )
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            Icons.Default.VolumeDown, contentDescription = "", tint = Color.Black,
                            modifier = Modifier.size(20.dp)
                        )

                        CustomSliderVolume(
                            value = volume,
                            onValueChange = {
                                volume = it
                                player.volume = it
                            },
                            modifier = Modifier.weight(1f)
                        )

                        Icon(
                            Icons.Default.VolumeUp, contentDescription = "", tint = Color.Black,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(30.dp))
                }

            }
        }

    }
}