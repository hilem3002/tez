package com.example.tez.ui.page.main.photo.answer

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.tez.R
import com.example.tez.ui.theme.Typography
import com.example.tez.ui.view.Screen
import com.example.tez.viewmodel.main.HomeViewmodel

@Composable
fun PhotoReviewOfAnswers(
    controller: NavController,
    appController: NavController,
    homeViewmodel: HomeViewmodel
) {

    val answerPhotos = homeViewmodel.answerPhotoBitmaps

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = 12.dp,
                    end = 12.dp,
                    top = 8.dp,
                    bottom = 8.dp
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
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
                text = "${answerPhotos.size} sayfa",
                fontFamily = Typography.bodyLarge.fontFamily,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            TextButton(
                onClick = {
                    homeViewmodel.addAGroup()
                    controller.navigate(Screen.HomeScreen.Home.route)
                },
                content = {
                    Text(
                        text = "Ekle",
                        fontFamily = Typography.bodyLarge.fontFamily,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                items(answerPhotos.size) { index ->
                    Image(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f),
                        bitmap = answerPhotos[index].asImageBitmap(),
                        contentDescription = "answerPhoto",
                        contentScale = ContentScale.Crop
                    )
                }
            }
            Card(
                modifier = Modifier
                    .padding(
                        bottom = 16.dp,
                        end = 16.dp
                    )
                    .size(42.dp)
                    .align(Alignment.BottomEnd),
                shape = CircleShape
            ) {
                IconButton(
                    onClick = {TODO()},
                    content = {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "delete"
                        )
                    }
                )
            }
        }
    }
}

/*@Composable
@Preview(showBackground = true)
fun PreviewPhotoReviewOfAnswers() {
    PhotoReviewOfAnswers(
        controller = rememberNavController(),
        appController = rememberNavController()
    )
}*/