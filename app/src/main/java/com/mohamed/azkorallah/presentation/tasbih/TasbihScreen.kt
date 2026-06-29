package com.mohamed.azkorallah.presentation.tasbih

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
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
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.data.data_sources.local.entity.TasbihEntity
import com.mohamed.azkorallah.presentation.common.SearchBar
import com.mohamed.azkorallah.presentation.tasbih.components.TasbihCard
import com.mohamed.azkorallah.ui.theme.DarkGreen
import com.mohamed.azkorallah.ui.theme.LightBrown
import com.mohamed.azkorallah.ui.theme.MainBackground

@Composable
fun TasbihScreen(
    viewModel: TasbihViewModel = hiltViewModel(),
    onBackClick: () -> Unit,
    onTasbihClicked: (Int) -> Unit,
    onTasbihAddClicked: () -> Unit,
    onTasbihEditClicked: (Int) -> Unit
) {
    val context = LocalContext.current

    val allTasbih by viewModel.allTasbihState.collectAsStateWithLifecycle()
    val searchText by viewModel.searchText.collectAsStateWithLifecycle()

    val filteredList = allTasbih.filter {
        it.tasbih.contains(searchText, ignoreCase = true)
    }


    val snackbarHostState = remember { SnackbarHostState() }
    var deletedTasbih by remember { mutableStateOf<TasbihEntity?>(null) }

    LaunchedEffect(deletedTasbih) {
        deletedTasbih?.let { tasbih ->

            val result = snackbarHostState.showSnackbar(
                message = "تم حذف التسبيح بنجاح",
                actionLabel = "تراجع",
                duration = SnackbarDuration.Long
            )

            if (result == SnackbarResult.ActionPerformed) {
                viewModel.upsertTasbih(tasbih)

                Toast.makeText(context, "تم اضافة التسبيح مره اخري", Toast.LENGTH_SHORT).show()
            }

            // delete value to not repeat
            deletedTasbih = null
        }
    }


    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState
            ) { snackbarData ->
                Snackbar(
                    containerColor = DarkGreen,
                    contentColor = Color.White,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.padding(16.dp),
                    action = {
                        snackbarData.visuals.actionLabel?.let { actionLabel ->
                            TextButton(
                                onClick = { snackbarData.performAction() }
                            ) {
                                Text(
                                    text = actionLabel,
                                    color = LightBrown,
                                    fontFamily = FontFamily(Font(R.font.medium)),
                                )
                            }
                        }
                    }
                ) {
                    Text(
                        text = snackbarData.visuals.message,
                        fontSize = 16.sp,
                        fontFamily = FontFamily(Font(R.font.rubik_medium)),
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    onTasbihAddClicked()
                },
                containerColor = DarkGreen,
                modifier = Modifier.offset(x = (-10).dp, y = (-10).dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Tasbih",
                    tint = Color.White
                )
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MainBackground)
                .padding(horizontal = 16.dp)
                .padding(paddingValues)
        ) {

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "التسبيحات",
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

            Spacer(modifier = Modifier.height(20.dp))

            SearchBar(
                label = "ابحث عن تسبيح...",
                text = searchText,
                onTextChange = { viewModel.onSearchChange(it) }
            )

            Spacer(modifier = Modifier.height(20.dp))


            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(filteredList) { item ->

                    TasbihCard(
                        tasbihEntity = item,
                        onDelete = { tasbihEntity ->
                            viewModel.deleteTasbih(tasbihEntity.id)

                            deletedTasbih = tasbihEntity
                        },
                        onEdit = { tasbihId ->
                            onTasbihEditClicked(tasbihId)
                        },
                        onTasbihClicked = { tasbihId ->
                            onTasbihClicked(tasbihId)
                        }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(30.dp))
                }
            }
        }
    }
}