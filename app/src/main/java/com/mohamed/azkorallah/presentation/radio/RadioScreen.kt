package com.mohamed.azkorallah.presentation.radio

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.presentation.common.SearchBar
import com.mohamed.azkorallah.presentation.radio.components.RadioCard
import com.mohamed.azkorallah.ui.theme.DarkGreen
import com.mohamed.azkorallah.ui.theme.MainBackground
import com.mohamed.azkorallah.utils.ResponseResult


@Composable
fun RadioScreen(
    onItemClick: (Int) -> Unit,
    onBackClick: () -> Unit,
    viewModel: RadioViewModel = hiltViewModel()
) {
    val radiosState by viewModel.radiosState.collectAsStateWithLifecycle()
    val searchText by viewModel.searchText.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBackground)
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
    ) {

        // 🔹 Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "الأذاعة الدينية",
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
            label = "ابحث عن اذاعة ...",
            text = searchText,
            onTextChange = { viewModel.onSearchChange(it) }
        )

        Spacer(modifier = Modifier.height(20.dp))

        when (val state = radiosState) {

            is ResponseResult.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = DarkGreen,
                        trackColor = Color.LightGray
                    )
                }
            }

            is ResponseResult.Success -> {

                val filteredList = state.data.filter {
                    it.name.contains(searchText, ignoreCase = true)
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    items(filteredList) { item ->
                        RadioCard(
                            imageUrl = item.img,
                            item = item.name,
                            onClick = { onItemClick(item.id) }
                        )
                    }
                }
            }

            is ResponseResult.Error -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(text = state.message ?: "حصل خطأ")

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {
                            viewModel.apply { getRadios() }
                        }
                    ) {
                        Text("إعادة المحاولة")
                    }
                }
            }
        }
    }
}