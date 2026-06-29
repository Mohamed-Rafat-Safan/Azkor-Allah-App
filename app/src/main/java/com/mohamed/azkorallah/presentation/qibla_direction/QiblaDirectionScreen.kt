package com.mohamed.azkorallah.presentation.qibla_direction

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.mohamed.azkorallah.presentation.common.HideNavigationBarOnly
import com.mohamed.azkorallah.presentation.qibla_direction.components.QiblaCompass
import com.mohamed.azkorallah.ui.theme.MainBackground

@Composable
fun QiblaDirectionScreen(
    modifier: Modifier = Modifier,
    viewModel: QiblaDirectionViewModel = hiltViewModel(),
) {
    val qibla by viewModel.qiblaDirectionState.collectAsState()
    val azimuth by viewModel.azimuthState.collectAsState()
    val locationState by viewModel.locationState.collectAsState()
    val locationName = listOfNotNull(
        locationState.getOrNull(0),
        locationState.getOrNull(1),
        locationState.getOrNull(2)
    ).joinToString(" - ")


    val rotation = qibla - azimuth

    LaunchedEffect(Unit) {
        viewModel.startSensor()
    }

    DisposableEffect(Unit) {
        onDispose { viewModel.startSensor() }
    }

    HideNavigationBarOnly()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBackground)
            .statusBarsPadding(),

        contentAlignment = Alignment.Center
    ) {

        QiblaCompass(
            locationName = locationName,
            rotation = rotation,
            onCurrentLocationClicked = {
                viewModel.getCurrentLocation()
            }
        )

    }
}