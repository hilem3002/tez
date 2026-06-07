package com.example.tez.ui.page.main.photo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.tez.R
import com.example.tez.ui.theme.Typography
import com.example.tez.ui.view.Screen
import com.example.tez.viewmodel.main.GroupViewmodel

@Composable
fun AddExamInfo(
    controller: NavController,
    appController: NavController,
    groupViewmodel: GroupViewmodel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                start = 32.dp,
                end = 32.dp,
                bottom = 32.dp,
                top = 78.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            stringResource(R.string.enter_exam_info),
            fontFamily = Typography.bodyLarge.fontFamily,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            ) {
                Text(
                    text = stringResource(R.string.name_surname),
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                TextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp)
                        .height(56.dp),
                    onValueChange = { fullName ->
                        groupViewmodel.fullName = fullName
                    },
                    value = groupViewmodel.fullName,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.name_surname),
                            fontFamily = Typography.bodyLarge.fontFamily,
                            fontSize = 12.sp
                        )
                    },
                    textStyle = TextStyle(
                        fontFamily = Typography.bodyLarge.fontFamily,
                        fontSize = 12.sp,
                    ),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "person",
                            tint = Color.Gray
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            ) {
                Text(
                    text = stringResource(R.string.no_title),
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                TextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp)
                        .height(56.dp),
                    onValueChange = { no ->
                        groupViewmodel.no = no
                    },
                    value = groupViewmodel.no,
                    textStyle = TextStyle(
                        fontFamily = Typography.bodyLarge.fontFamily,
                        fontSize = 12.sp,
                    ),
                    placeholder = {
                        Text(
                            text = stringResource(R.string.example_no),
                            fontFamily = Typography.bodyLarge.fontFamily,
                            fontSize = 12.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "no",
                            tint = Color.Gray
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
            }
        }
        Column(
            modifier = Modifier
                .padding(top = 92.dp)
                .fillMaxWidth()
                .wrapContentHeight()
        ) {
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                onClick = {
                    controller.navigate(Screen.AddExamScreen.AddExamOfExams.route)
                },
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.continue_to_photos),
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    thickness = 1.dp,
                )
                Box(
                    modifier =
                        Modifier
                            .size(12.dp)
                            .background(Color.Gray, CircleShape)
                )
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    thickness = 1.dp,
                )
            }
            OutlinedButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                onClick = {
                    groupViewmodel.clearExamInfo()
                },
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.clear),
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

}