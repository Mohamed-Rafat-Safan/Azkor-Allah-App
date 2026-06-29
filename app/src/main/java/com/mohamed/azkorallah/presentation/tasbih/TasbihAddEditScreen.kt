package com.mohamed.azkorallah.presentation.tasbih

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.mohamed.azkorallah.R
import com.mohamed.azkorallah.data.data_sources.local.entity.TasbihEntity
import com.mohamed.azkorallah.ui.theme.DarkGreen

@Composable
fun TasbihAddEditScreen(
    tasbihId: Int = 0,
    isEditMode: Boolean,
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit,
    viewModel: TasbihViewModel = hiltViewModel()
) {
    val context = LocalContext.current

    if (isEditMode) {
        viewModel.getTasbihById(tasbihId)
    }

    val tasbihState by viewModel.tasbihState.collectAsState()

    var title by remember { mutableStateOf(tasbihState?.tasbih ?: "") }
    var description by remember { mutableStateOf(tasbihState?.description ?: "") }
    var maxCount by remember { mutableStateOf("") }
    var lastMaxCount by remember { mutableStateOf("") }
    var isOpen by remember { mutableStateOf(false) }

    LaunchedEffect(tasbihState) {
        title = tasbihState?.tasbih ?: ""
        description = tasbihState?.description ?: ""
        maxCount = tasbihState?.count?.toString() ?: ""
        lastMaxCount = tasbihState?.count?.toString() ?: ""
    }


    Column(
        modifier = Modifier
            .background(Color(0xFFF5F5F5))
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(state = rememberScrollState())
            .padding(horizontal = 16.dp),
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (isEditMode) "عدل التسبيح" else "أضف تسبيح",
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

        Spacer(modifier = Modifier.height(60.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.beads),
                contentDescription = null,
                modifier = Modifier.size(80.dp)
            )
        }

        Spacer(modifier = Modifier.height(50.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = "التسبيح",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily(Font(R.font.rubik_medium))
            )

            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                placeholder = { Text("ادخل التسبيح هنا") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next   // 👈 يظهر زر Next
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    // لون النص
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,

                    // لون الـ border
                    focusedBorderColor = DarkGreen,
                    unfocusedBorderColor = Color.Gray,

                    // لون الـ placeholder
                    focusedPlaceholderColor = Color.Gray,
                    unfocusedPlaceholderColor = Color.Gray,

                    // لون الكيرسور
                    cursorColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(26.dp))

            Text(
                text = "الوصف",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily(Font(R.font.rubik_medium))
            )

            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                placeholder = {
                    Text(
                        text = "ادخل وصف للتسبيح ان وجد"
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                colors = OutlinedTextFieldDefaults.colors(

                    // لون النص
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,

                    // لون الـ border
                    focusedBorderColor = DarkGreen,
                    unfocusedBorderColor = Color.Gray,

                    // لون الـ placeholder
                    focusedPlaceholderColor = Color.Gray,
                    unfocusedPlaceholderColor = Color.Gray,

                    // لون الكيرسور
                    cursorColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(26.dp))

            // الوصف
            Text(
                text = "القيمة القصوى للتسبيح",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily(Font(R.font.rubik_medium))
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                OutlinedTextField(
                    value = maxCount,
                    onValueChange = {
                        maxCount = it
                        lastMaxCount = it
                        isOpen = false
                    },
                    enabled = !isOpen,
                    placeholder = {
                        Text(text = "ادخل عدد التسبيح")
                    },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done
                    ),
                    maxLines = 1,
                    colors = OutlinedTextFieldDefaults.colors(

                        // لون النص
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        disabledTextColor = Color.LightGray,

                        // لون الـ border
                        focusedBorderColor = DarkGreen,
                        unfocusedBorderColor = Color.Gray,
                        disabledBorderColor = Color.LightGray,

                        // لون الـ placeholder
                        focusedPlaceholderColor = Color.Gray,
                        unfocusedPlaceholderColor = Color.Gray,
                        disabledPlaceholderColor = Color.LightGray,

                        // لون الكيرسور
                        cursorColor = Color.Black,
                    )
                )

                Spacer(modifier = Modifier.width(8.dp))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (isOpen) DarkGreen else Color.Transparent
                        )
                        .border(
                            width = 1.dp,
                            color = DarkGreen,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .clickable {
                            isOpen = !isOpen
                            if (isOpen) {
                                lastMaxCount = maxCount
                                maxCount = ""
                            } else {
                                maxCount = lastMaxCount
                            }
                        }
                        .padding(horizontal = 40.dp, vertical = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "مفتوح",
                        color = if (isOpen) Color.White else DarkGreen,
                        fontFamily = FontFamily(Font(R.font.rubik_medium))
                    )
                }
            }
        }


        Spacer(modifier = Modifier.height(56.dp))

        val tasbihState by viewModel.tasbihState.collectAsState()

        Button(
            onClick = {
                val tasbihEntity = if (isEditMode) {
                    tasbihState?.copy(
                        tasbih = title,
                        description = description,
                        count = if (maxCount == "") 0 else maxCount.toInt()
                    )
                } else {
                    TasbihEntity(
                        tasbih = title,
                        description = description,
                        count = if (maxCount == "") 0 else maxCount.toInt()
                    )
                }
                tasbihEntity?.let {
                    if (tasbihEntity.tasbih != ""){
                        viewModel.upsertTasbih(tasbihEntity)
                        if (isEditMode) {
                            Toast.makeText(context, "تم تعديل التسبيح بنجاح", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(context, "تم حفظ التسبيح بنجاح", Toast.LENGTH_SHORT).show()
                        }
                        onSaveClick()
                    }else{
                        Toast.makeText(context, "ادخل التسبيح", Toast.LENGTH_SHORT).show()
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = DarkGreen
            )
        ) {
            Text(
                text = if (isEditMode) "حفظ" else "اضف",
                color = Color.White,
                fontSize = 18.sp,
                fontFamily = FontFamily(Font(R.font.medium))
            )
        }
    }
}


