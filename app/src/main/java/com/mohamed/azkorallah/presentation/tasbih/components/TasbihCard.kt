package com.mohamed.azkorallah.presentation.tasbih.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.RippleConfiguration
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.data.data_sources.local.entity.TasbihEntity
import com.mohamed.azkorallah.ui.theme.DarkGreen
import com.mohamed.azkorallah.ui.theme.LightBrown
import com.mohamed.azkorallah.ui.theme.LightGreen1


@Composable
fun TasbihCard(
    tasbihEntity: TasbihEntity,
    onDelete: (TasbihEntity) -> Unit,
    onEdit: (tasbihId: Int) -> Unit,
    onTasbihClicked: (tasbihId: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val percentage =
        if (tasbihEntity.count == 0) 0 else ((tasbihEntity.completedNum.toFloat() / tasbihEntity.count) * 100).toInt()

    val progress = if (tasbihEntity.count == 0) 1f else
        tasbihEntity.completedNum.toFloat() / tasbihEntity.count.toFloat()  // من 0f إلى 1f


    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onTasbihClicked(tasbihEntity.id) },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(
            modifier = Modifier
                .background(Color.White)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(
                                color = LightBrown, shape = CircleShape
                            )
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = tasbihEntity.tasbih,
                        fontSize = 18.sp,
                        color = Color.Black,
                        fontFamily = FontFamily(Font(R.font.medium)),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val rippleColor = if (isSystemInDarkTheme()) DarkGreen else DarkGreen

                    CompositionLocalProvider(
                        LocalRippleConfiguration provides RippleConfiguration(
                            color = rippleColor
                        )
                    ) {
                        IconButton(
                            onClick = { onEdit(tasbihEntity.id) },
                            modifier = Modifier.size(30.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.EditNote,
                                contentDescription = "Edit",
                                tint = DarkGreen,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        IconButton(
                            onClick = { onDelete(tasbihEntity) },
                            modifier = Modifier.size(30.dp)
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.delete),
                                contentDescription = "Delete",
                                tint = DarkGreen,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }

            if (tasbihEntity.description != "") {
                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = tasbihEntity.description,
                    fontSize = 16.sp,
                    color = Color.Gray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontFamily = FontFamily(Font(R.font.hafs))
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .background(LightGreen1, RoundedCornerShape(16.dp))
                        .padding(horizontal = 12.dp, vertical = 3.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.mandala),
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            colorFilter = ColorFilter.tint(DarkGreen)
                        )

                        Spacer(modifier = Modifier.width(6.dp))

                        Text(
                            text = if (tasbihEntity.count == 0) "الهدف: مفتوح" else "الهدف: ${tasbihEntity.count}",
                            fontSize = 12.sp,
                            color = DarkGreen,
                            fontFamily = FontFamily(Font(R.font.rubik_regular))
                        )
                    }
                }


                Text(
                    text = if (tasbihEntity.count == 0) "مستمر: ${tasbihEntity.completedNum} مره" else "تم انجاز $percentage%",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    fontFamily = FontFamily(Font(R.font.rubik_regular))
                )

            }


            Spacer(modifier = Modifier.height(18.dp))


            LinearProgressIndicator(
                progress = { progress }, // بدل progress: Float
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = DarkGreen,
                trackColor = Color.LightGray
            )

        }
    }
}