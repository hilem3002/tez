package com.example.tez.ui.page.intro

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tez.R
import com.example.tez.ui.theme.Typography
import com.example.tez.viewmodel.intro.IntroViewmodel

@Composable
fun IntroBackground(
    introViewmodel: IntroViewmodel
) {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.84f),
            shape = RoundedCornerShape(bottomStart = 48.dp, bottomEnd = 48.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TextButton(
                    onClick = {
                        introViewmodel.onClickSkip()
                    },
                    modifier = Modifier
                        .align(Alignment.End),
                    content = {
                        Text(
                            text = stringResource(R.string.skip_the_intro),
                            fontWeight = FontWeight.Bold,
                            fontFamily = Typography.bodyLarge.fontFamily,
                            fontSize = 12.sp
                        )
                    }
                )
                when (introViewmodel.introStep) {
                    0 -> IntroInfo(
                        title = stringResource(R.string.evaluate_with_ai_title),
                        image = painterResource(R.drawable.ic_launcher_background)
                    )
                    1 -> IntroInfo(
                        title = stringResource(R.string.detect_potential_copies_title),
                    )
                    2 -> IntroInfo(
                        title = stringResource(R.string.evaluate_exam_success_title)
                    )
                    3 -> introViewmodel.onClickSkip()
                }
            }
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp)
        ) {
            Card(
                modifier = Modifier
                    .size(56.dp)
                    .align(Alignment.CenterEnd),
                shape = CircleShape
            ) {
                IconButton(
                    onClick = {
                        introViewmodel.onClickNext()
                    },
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "next",
                    )
                }
            }
            Row(
                modifier = Modifier
                    .wrapContentSize()
                    .align(Alignment.Center),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(3) { index ->
                    StepCircle(
                        isActive = index == introViewmodel.introStep
                    )
                }
            }
        }
    }
}

@Composable
fun StepCircle(
    isActive : Boolean
) {
    Card(
        modifier = Modifier
            .size(12.dp),
        shape = CircleShape
    ) {}
}

@Composable
fun IntroInfo(
    title: String = stringResource(R.string.evaluate_with_ai_title),
    image : Painter = painterResource(R.drawable.ic_launcher_background)
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            fontFamily = Typography.bodyLarge.fontFamily,
            fontSize = 32.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth(0.84f)
        )
        Text(
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth(0.64f),
            text = stringResource(R.string.evaluate_with_ai_description),
            fontFamily = Typography.bodyLarge.fontFamily,
            fontSize = 12.sp,
            textAlign = TextAlign.Center
        )
        Image(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 32.dp),
            painter = image,
            contentDescription = "introImage"
        )
    }
}

@Composable
@Preview(showBackground = true)
fun PreviewIntroBackground() {
    IntroBackground(
        introViewmodel = IntroViewmodel()
    )
}