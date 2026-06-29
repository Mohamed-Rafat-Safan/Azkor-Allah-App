package com.mohamed.azkorallah.presentation.home

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.presentation.home.components.AutoSlidingCarousel
import com.mohamed.azkorallah.presentation.home.components.SectionIslamicServices
import com.mohamed.azkorallah.presentation.home.components.SectionTimeRemainingAdhan
import com.mohamed.azkorallah.presentation.prayer_times.PrayerTimesViewModel
import com.mohamed.azkorallah.ui.theme.PrimaryGreen
import com.mohamed.azkorallah.utils.Screen


@Composable
fun HomeScreen(
    navigateTo: (Screen) -> Unit,
    homeViewModel: HomeViewModel = hiltViewModel(),
    prayerTimeViewModel: PrayerTimesViewModel = hiltViewModel(),
) {
    val locationState by prayerTimeViewModel.locationState.collectAsState()

    val context = LocalContext.current
    val activity = context as Activity

    var permissionDenied by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->

        val fine = result[Manifest.permission.ACCESS_FINE_LOCATION] == true
        val coarse = result[Manifest.permission.ACCESS_COARSE_LOCATION] == true

        if (fine || coarse) {
            permissionDenied = false
            homeViewModel.fetchLocation()
        } else {
            permissionDenied = true
        }
    }

    // أول مرة بس
    LaunchedEffect(Unit) {
        val fineGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val coarseGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (fineGranted || coarseGranted) {
            homeViewModel.fetchLocation()
        } else {
            launcher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.main_background))
            .padding(horizontal = 16.dp)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(top = 16.dp, bottom = 30.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "location",
                    tint = PrimaryGreen,
                    modifier = Modifier.size(26.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        text = "المدينة الحالية",
                        color = PrimaryGreen,
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.rubik_regular)),
                    )

                    Text(
                        text = listOfNotNull(
                            locationState.getOrNull(0),
                            locationState.getOrNull(1),
                            locationState.getOrNull(2)
                        ).joinToString(" - "),
                        color = Color.Black,
                        fontSize = 14.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontFamily = FontFamily(Font(R.font.rubik_medium)),
                    )
                }
            }

            Spacer(modifier = Modifier.width(20.dp))

            Text(
                text = stringResource(R.string.app_name),
                fontSize = 24.sp,
                fontFamily = FontFamily(Font(R.font.decotype)),
                color = PrimaryGreen,
            )
        }


        Spacer(modifier = Modifier.height(20.dp))

        AutoSlidingCarousel()

        Text(
            text = stringResource(R.string.nextPrayer),
            modifier = Modifier
                .padding(top = 26.dp),
            fontFamily = FontFamily(Font(R.font.rubik_bold)),
            fontSize = 18.sp,
            color = Color.Black,
        )

        Spacer(modifier = Modifier.height(6.dp))

        SectionTimeRemainingAdhan(prayerTimeViewModel)

        Spacer(modifier = Modifier.height(36.dp))

        SectionIslamicServices(onServiceCardClick = { screen ->
            navigateTo(screen)
        })
    }

    // 👇 Dialog لو المستخدم رفض الإذن
    if (permissionDenied) {
        LocationPermissionDialog(
            activity = activity,
            launcher = launcher,
            onUseCairo = {
                homeViewModel.useCairoAsDefault()
            },
            onDismiss = {
                permissionDenied = false
            }
        )
    }

}


@Composable
fun LocationPermissionDialog(
    activity: Activity,
    launcher: ActivityResultLauncher<Array<String>>,
    onUseCairo: () -> Unit,
    onDismiss: () -> Unit
) {
    val showPermissionButton =
        ActivityCompat.shouldShowRequestPermissionRationale(
            activity,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) || ActivityCompat.shouldShowRequestPermissionRationale(
            activity,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )

    AlertDialog(
        onDismissRequest = {},

        confirmButton = {
            TextButton(
                onClick = {
                    onDismiss()
                    onUseCairo()
                }
            ) {
                Text("استخدام القاهرة")
            }
        },

        dismissButton = {
            if (showPermissionButton) {
                TextButton(
                    onClick = {
                        onDismiss()
                        launcher.launch(
                            arrayOf(
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            )
                        )
                    }
                ) {
                    Text("السماح بالموقع")
                }
            }
        },

        title = { Text("تشغيل الموقع") },

        text = {
            Text(
                "يمكنك السماح بالوصول إلى موقعك للحصول على مواقيت أدق، " +
                        "أو استخدام موقع القاهرة كموقع افتراضي."
            )
        }
    )
}


@Preview(showBackground = true)
@Composable
private fun PreviewHomeScreen() {
    HomeScreen({})
}



