package com.mohamed.azkorallah.presentation.common.navigation_drawer

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.presentation.common.HideNavigationBarOnly

@Composable
fun DrawerContent(selectedDrawer: Int, onItemSelected: (Int) -> Unit) {
    HideNavigationBarOnly()

    ModalDrawerSheet(
        drawerContainerColor = colorResource(R.color.main_background),
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Spacer(modifier = Modifier.height(16.dp))

                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logo",
                    modifier = Modifier
                        .size(130.dp)
                        .background(Color.White, shape = CircleShape)
                        .clip(CircleShape)
                        .border(
                            width = 2.dp,
                            color = colorResource(R.color.dark_brown),
                            shape = CircleShape
                        )
                        .padding(8.dp)
                        .align(Alignment.CenterHorizontally)
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "اذْكُرُ اللَّه",
                    fontFamily = FontFamily(Font(R.font.decotype)),
                    fontSize = 32.sp,
                    color = colorResource(R.color.black),
                    modifier = Modifier.align(alignment = Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(45.dp))

                itemsNavigationDrawer.forEachIndexed { index, item ->
                    NavigationDrawerItem(
                        label = {
                            Text(
                                text = stringResource(item.titleResId),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.cairo_bold)),
                                color = colorResource(R.color.black)
                            )
                        },
                        selected = index == selectedDrawer,
                        onClick = { onItemSelected(index) },
                        icon = {
                            Image(
                                painter = painterResource(id = item.iconResId),
                                contentDescription = stringResource(id = item.titleResId),
                                modifier = Modifier.size(22.dp),
                                colorFilter = ColorFilter.tint(colorResource(R.color.dark_brown))
                            )
                        },
                        badge = {
                            item.badgeCount?.let {
                                Text(
                                    text = it.toString(),
                                    fontFamily = FontFamily(Font(R.font.medium)),
                                    color = colorResource(R.color.brown)
                                )
                            }
                        },
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                        colors = NavigationDrawerItemDefaults.colors(
                            selectedContainerColor = Color.Transparent,
                            unselectedContainerColor = Color.Transparent,
                            selectedIconColor = Color.Black,
                            unselectedIconColor = Color.Black,
                            selectedTextColor = Color.Black,
                            unselectedTextColor = Color.Black
                        )
                    )
                }
            }


            Image(
                painter = painterResource(id = R.drawable.mosque1),
                contentDescription = "Logo",
                colorFilter = ColorFilter.tint(colorResource(R.color.light_brown)),
                modifier = Modifier
                    .fillMaxWidth()
            )
        }
    }
}
