package com.mohamed.azkorallah.presentation.common

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.mohamed.azkorallah.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyToolbar(
    titleContent: @Composable () -> Unit = {},
    navigationIconClick: @Composable () -> Unit = {},
    moveToSearch: () -> Unit,
    showBookmark: Boolean,
    isBookmarked: Boolean = false,
    onBookmarkClick: () -> Unit = {},
) {

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        TopAppBar(
            title = {
                titleContent()
            },
            navigationIcon = {
                navigationIconClick()
            },
            actions = {
                if (showBookmark) {
                    IconButton(onClick = { onBookmarkClick() }) {

                        val iconRes =
                            if (isBookmarked) R.drawable.ic_bookmark_fille
                            else R.drawable.ic_bookmark_border

                        Icon(
                            imageVector = ImageVector.vectorResource(iconRes),
                            contentDescription = "Bookmark",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                IconButton(onClick = { moveToSearch() }) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Color.White,
                        modifier = Modifier.size(30.dp)
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = colorResource(R.color.dark_brown),
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White,
                actionIconContentColor = Color.White
            )
        )
    }
}


@Preview(showBackground = true)
@Composable
private fun PreviewMyToolbar() {
    MyToolbar({}, {}, {}, false, false, {})
}