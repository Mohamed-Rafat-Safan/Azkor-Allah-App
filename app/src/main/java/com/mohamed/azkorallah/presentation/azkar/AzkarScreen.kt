package com.mohamed.azkorallah.presentation.azkar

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
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.presentation.azkar.components.AzkarCard
import com.mohamed.azkorallah.presentation.common.SearchBar
import com.mohamed.azkorallah.ui.theme.DarkGreen
import com.mohamed.azkorallah.ui.theme.MainBackground

@Composable
fun AzkarScreen(
    onItemClick: (String) -> Unit,
    onBackClick: () -> Unit,
    viewModel: AzkarViewModel = hiltViewModel()
) {
    val azkarCategory by viewModel.azkarCategoryState.collectAsState()

    val searchText by viewModel.searchText.collectAsState()

    val filteredList = azkarCategory.filter {
        it.category.contains(searchText, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBackground)
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "الأذكار والأدعية",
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
            label =  "ابحث عن ذكر أو دعاء...",
            text = searchText,
            onTextChange = { viewModel.onSearchChange(it) }
        )

        Spacer(modifier = Modifier.height(20.dp))


        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(filteredList) { item ->
                AzkarCard(
                    item = item.category,
                    onClick = { onItemClick(item.category) }
                )
            }

            item {
                Spacer(modifier = Modifier.height(30.dp))
            }
        }

    }
}

