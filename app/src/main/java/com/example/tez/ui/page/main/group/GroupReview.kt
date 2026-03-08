package com.example.tez.ui.page.main.group

import android.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColor
import com.example.tez.R
import com.example.tez.ui.theme.Typography

@Composable
fun GroupReview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(
                bottomStart = 24.dp,
                bottomEnd = 24.dp
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .padding(
                        start = 12.dp,
                        end = 12.dp,
                        top = 12.dp,
                        bottom = 16.dp
                    ),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    IconButton(
                        onClick = {TODO()},
                        content = {
                            Icon(
                                imageVector = Icons.Default.KeyboardArrowLeft,
                                contentDescription = "back"
                            )
                        }
                    )
                    Text(
                        text = "9/A sınıfı matematik",
                        fontFamily = Typography.bodyLarge.fontFamily,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.Center)
                    )
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .padding(
                            start = 6.dp,
                            end = 6.dp
                        )
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(28.dp),
                        shape = RoundedCornerShape(
                            topStart = 12.dp,
                            topEnd = 12.dp,
                            bottomStart = 12.dp,
                            bottomEnd = 12.dp
                        ),
                        colors = CardDefaults.cardColors(
                            containerColor = androidx.compose.ui.graphics.Color.White
                        )
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth(0.8f)
                                .height(28.dp),
                            shape = RoundedCornerShape(
                                topStart = 12.dp,
                                topEnd = 12.dp,
                                bottomStart = 12.dp,
                                bottomEnd = 12.dp
                            ),
                            colors = CardDefaults.cardColors(
                                containerColor = androidx.compose.ui.graphics.Color.Green
                            )
                        ) {}
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "28 sınav",
                            fontWeight = FontWeight.Bold,
                            fontFamily = Typography.bodyLarge.fontFamily,
                            fontSize = 13.sp
                        )
                        Row(
                            modifier = Modifier
                                .wrapContentWidth(),
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "84/100",
                                fontWeight = FontWeight.Bold,
                                fontFamily = Typography.bodyLarge.fontFamily,
                                fontSize = 13.sp
                            )
                            Text(
                                text = "puan",
                                fontWeight = FontWeight.Bold,
                                fontFamily = Typography.bodyLarge.fontFamily,
                                fontSize = 10.sp
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            start = 6.dp,
                            end = 6.dp
                        ),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        modifier = Modifier
                            .height(38.dp)
                            .width(138.dp),
                        onClick = {TODO()},
                        content = {
                            Text(
                                text = stringResource(R.string.detect_copy),
                                fontWeight = FontWeight.Bold,
                                fontSize = 8.sp,
                                fontFamily = Typography.bodyLarge.fontFamily
                            )
                        },
                        shape = RoundedCornerShape(12.dp)
                    )
                    Button(
                        modifier = Modifier
                            .height(38.dp)
                            .width(138.dp),
                        onClick = {TODO()},
                        content = {
                            Text(
                                text = stringResource(R.string.view_exams),
                                fontWeight = FontWeight.Bold,
                                fontSize = 8.sp,
                                fontFamily = Typography.bodyLarge.fontFamily
                            )
                        },
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedButton(
                        modifier = Modifier
                            .size(38.dp),
                        onClick = {TODO()},
                        content = {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "add"
                            )
                        },
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(0.dp)
                    )
                }
            }
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            Text(
                text = stringResource(R.string.highest_scores),
                fontWeight = FontWeight.Bold,
                fontFamily = Typography.bodyLarge.fontFamily,
                fontSize = 13.sp,
            )
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 12.dp)
            ) {
                items(count = 10) {
                    ExamCard()
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun PreviewGroupReview() {
    GroupReview()
}


