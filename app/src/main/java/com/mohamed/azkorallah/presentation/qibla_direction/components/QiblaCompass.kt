package com.mohamed.azkorallah.presentation.qibla_direction.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.ui.theme.MainBackground

@Composable
fun QiblaCompass(
    locationName: String,
    rotation: Float, // qibla - azimuth
    onCurrentLocationClicked: () -> Unit
) {

    val animatedRotation by animateFloatAsState(
        targetValue = rotation,
        label = "rotation"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBackground)
            .verticalScroll(rememberScrollState())
            .padding(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        QiblaHeader(locationName, onCurrentLocationClicked)

        Spacer(modifier = Modifier.height(36.dp))

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(300.dp)
        ) {

            // Shadow Circle
            Box(
                modifier = Modifier
                    .size(280.dp)
                    .shadow(
                        elevation = 20.dp,
                        shape = CircleShape,
                        ambientColor = Color.Black.copy(alpha = 0.2f),
                        spotColor = Color.Black.copy(alpha = 0.2f)
                    )
                    .background(Color.White, CircleShape)
            )

            // ✅ Compass بتلف
            Image(
                painter = painterResource(R.drawable.compass),
                contentDescription = null,
                modifier = Modifier
                    .size(240.dp)
                    .graphicsLayer {
                        rotationZ = animatedRotation
                    }
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .shadow(
                    elevation = 8.dp,
                    shape = CircleShape
                )
                .background(
                    color = Color.White.copy(alpha = 0.9f),
                    shape = CircleShape
                )
                .padding(horizontal = 20.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "${animatedRotation.toInt()}°",
                fontSize = 26.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1C3D2B)
            )
        }


        Spacer(modifier = Modifier.height(36.dp))

        CalibrationMessage()
    }
}
