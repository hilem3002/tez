package com.example.tez.ui.page.main.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.tez.R
import com.example.tez.model.dto.group.ResolvedGroupDTO
import com.example.tez.ui.theme.Typography
import com.example.tez.ui.view.Screen
import com.example.tez.viewmodel.main.GroupViewmodel
import com.example.tez.viewmodel.main.HomeViewmodel

@Composable
fun GroupCard(
    resoledGroupDto: ResolvedGroupDTO,
    homeViewmodel: HomeViewmodel,
    groupViewmodel: GroupViewmodel,
    appController: NavController
) {

    val groups = homeViewmodel.groups.collectAsState().value

    Card(
        modifier = Modifier
            .width(226.dp)
            .height(96.dp)
            .padding(end = 16.dp),
        shape = RoundedCornerShape(24.dp),
        onClick = {

            // setting the clicked group
            val groupIndex = groups.indexOf(resoledGroupDto)

            groupViewmodel.setCurrentGroup(groupIndex, groups)
            groupViewmodel.setAverage()
            appController.navigate(Screen.MainScreen.GroupScreen.route)

        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = 16.dp,
                    end = 16.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = resoledGroupDto.name,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontSize = 18.sp,
                    fontFamily = Typography.bodyLarge.fontFamily
                )
                Text(
                    text = resoledGroupDto.examCount.toString()+" "+stringResource(R.string.exam),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontSize = 13.sp,
                    fontFamily = Typography.bodyLarge.fontFamily
                )
            }
            Card(
                modifier = Modifier.size(52.dp),
                shape = CircleShape,
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    var average by remember { mutableDoubleStateOf(groupViewmodel.calculateAverage()) }

                    Text(
                        text = average.toString(),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        fontFamily = Typography.bodyLarge.fontFamily
                    )
                    Text(
                        text = stringResource(R.string.score),
                        fontSize = 9.sp,
                        fontFamily = Typography.bodyLarge.fontFamily
                    )
                }
            }
        }
    }
}

/*@Composable
@Preview(showBackground = true)
fun PreviewGroupCard() {
    GroupCard()
}*/