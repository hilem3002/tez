package com.example.tez.ui.page.main.group

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.tez.R
import com.example.tez.model.dto.group.ResolvedGroupDTO
import com.example.tez.ui.page.main.ExamCard
import com.example.tez.ui.theme.Typography
import com.example.tez.ui.view.Screen
import com.example.tez.viewmodel.main.GroupViewmodel

@Composable
fun GroupDetails(
    controller: NavController,
    appController: NavController,
    groupViewmodel: GroupViewmodel
) {

    val group = groupViewmodel.group.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(
                bottomStart = 24.dp,
                bottomEnd = 24.dp
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .padding(
                        start = 12.dp,
                        end = 12.dp,
                        top = 12.dp,
                    )
            ) {
                IconButton(
                    onClick = {
                        controller.navigateUp()
                    },
                    content = {
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowLeft,
                            contentDescription = "back"
                        )
                    }
                )
                Text(
                    text = group?.name ?: "",
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .align(Alignment.Center)
                )
                IconButton(
                    modifier = Modifier
                        .align(Alignment.CenterEnd),
                    onClick = {
                        controller.navigate(Screen.GroupScreen.AddExamScreen.route)
                    },
                    content = {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "add"
                        )
                    }
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(
                    6.dp,
                    Alignment.CenterHorizontally
                ),
            ) {
                Text(
                    text = "${group?.examCount} ${stringResource(R.string.exam)}",
                    fontWeight = FontWeight.Bold,
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 13.sp
                )
                Text(
                    text = "${groupViewmodel.average}/100",
                    fontWeight = FontWeight.Bold,
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 13.sp
                )
            }
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = 12.dp,
                    end = 12.dp,
                    bottom = 12.dp
                )
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                group?.let { group ->
                    items(count = group.examCount) {
                        ExamCard()
                    }
                }
            }
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .align(Alignment.BottomCenter),
                onClick = {TODO()},
                content = {
                    Text(
                        text = stringResource(R.string.assess_all),
                        fontWeight = FontWeight.Bold,
                        fontFamily = Typography.bodyLarge.fontFamily,
                        fontSize = 13.sp
                    )
                },
                shape = RoundedCornerShape(16.dp)
            )
        }
    }
}

/*@Composable
@Preview(showBackground = true)
fun PreviewGroupDetails() {
    GroupDetails(
        controller = rememberNavController(),
        appController = rememberNavController()
    )
}*/