package com.example.tez.ui.page.sign

import android.annotation.SuppressLint
import android.widget.Toast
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
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.tez.R
import com.example.tez.ui.theme.Typography
import com.example.tez.ui.view.Screen
import com.example.tez.viewmodel.sign.SignUpViewmodel

@Composable
fun SignUp(
    signUpViewmodel: SignUpViewmodel,
    controller: NavController,
    appController: NavController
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
            stringResource(R.string.welcome),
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
                    onValueChange = { nameSurname ->
                        signUpViewmodel.nameSurname = nameSurname
                    },
                    value = signUpViewmodel.nameSurname,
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
                    text = stringResource(R.string.email),
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                TextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp)
                        .height(56.dp),
                    onValueChange = { email ->
                        signUpViewmodel.email = email
                    },
                    value = signUpViewmodel.email,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.example_email),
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
                            imageVector = Icons.Default.Email,
                            contentDescription = "email",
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
                    text = stringResource(R.string.username),
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                TextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp)
                        .height(56.dp),
                    onValueChange = { username ->
                        signUpViewmodel.username = username
                    },
                    value = signUpViewmodel.username,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.example_username),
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
                            imageVector = Icons.Default.Info,
                            contentDescription = "username",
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
                    text = stringResource(R.string.password),
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                TextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp)
                        .height(56.dp),
                    onValueChange = { password ->
                        signUpViewmodel.password = password
                    },
                    value = signUpViewmodel.password,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.example_password),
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
                            imageVector = Icons.Default.Lock,
                            contentDescription = "lock",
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
                    .wrapContentHeight(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = stringResource(R.string.password_again),
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                TextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    onValueChange = { passwordAgain ->
                        signUpViewmodel.passwordAgain = passwordAgain
                    },
                    value = signUpViewmodel.passwordAgain,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.example_password),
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
                            imageVector = Icons.Default.Lock,
                            contentDescription = "lock",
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
                Text(
                    text = stringResource(R.string.sign_up_password_warning),
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 10.sp
                )
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
        ) {
            OnSignUp(
                signUpViewmodel = signUpViewmodel,
                appController = appController
            )
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                onClick = {
                    signUpViewmodel.onClickSingUp()
                },
                shape = RoundedCornerShape(16.dp),
                enabled = !signUpViewmodel.isSignUpProcess
            ) {
                Text(
                    text = stringResource(R.string.sign_up),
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
                    controller.navigateUp()
                },
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.sing_in),
                    fontFamily = Typography.bodyLarge.fontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun OnSignUp(
    signUpViewmodel: SignUpViewmodel,
    appController : NavController
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            signUpViewmodel.isSignUpSucceed.collect { signUpSuccess ->
                when(signUpSuccess) {
                    true -> appController.navigate(Screen.AppScreen.MainScreen.route)
                    false -> {
                        Toast.makeText(context, "Kayıt sırasında bir hata oluştu", Toast.LENGTH_SHORT).show()
                    }
                }
                signUpViewmodel.isSignUpProcess = false
            }
        }
    }
}

/*@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun PreviewSignUp() {
    SignUp(
        signUpViewmodel = SignUpViewmodel(),
        controller = rememberNavController(),
        appController = rememberNavController()
    )
}*/
