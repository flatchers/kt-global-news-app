package com.example.globalnews.presentation.screen.register

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.globalnews.R
import com.example.globalnews.newsapp.util.Result
import com.example.globalnews.presentation.navigation.Screen
import com.example.globalnews.presentation.screen.viewmodel.RegisterScreenViewModel
import com.example.globalnews.presentation.ui.component.StyledButton

@Composable
fun RegisterScreen(
    onNavigateTo: (Screen) -> Unit,
    viewModel: RegisterScreenViewModel = hiltViewModel(),
) {
    RegisterView(
        onNavigateTo = onNavigateTo,
        viewModel = viewModel,
    )
}

@Composable
fun RegisterView(
    onNavigateTo: (Screen) -> Unit = {},
    viewModel: RegisterScreenViewModel,
) {
    val context = LocalContext.current
    LaunchedEffect(viewModel.registerResult) {
        viewModel.registerResult?.let { registerResult ->
            when(registerResult) {
                is Result.Success<*> -> {
                    onNavigateTo(Screen.Main)
                }
                is Result.Failure<*> -> {
                    Toast.makeText(
                        context,
                        registerResult.msg,
                        Toast.LENGTH_LONG).show()
                }
            }
            viewModel.resetRegisterResult()
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(id = R.string.app_name),
            fontSize = 30.sp
        )
        Image(
            painter = painterResource(R.drawable.registration),
            contentDescription = "News app login description"
        )

        OutlinedTextField(
            modifier = Modifier.padding(top = 10.dp),
            value = viewModel.username,
            onValueChange = viewModel::update_username,
            leadingIcon = {
                Icon(
                    painter = rememberVectorPainter(image = Icons.Outlined.Person),
                    contentDescription = null
                )
            },
            placeholder = {
                Text(text = stringResource(id = R.string.enter_username))
            }
        )

        OutlinedTextField(
            modifier = Modifier.padding(top = 10.dp),
            value = viewModel.email,
            onValueChange = viewModel::update_email,
            leadingIcon = {
                Icon(
                    painter = rememberVectorPainter(image = Icons.Outlined.Email),
                    contentDescription = null
                )
            },
            placeholder = {
                Text(text = stringResource(id = R.string.enter_email))
            }
        )

        OutlinedTextField(
            modifier = Modifier.padding(top = 10.dp),
            value = viewModel.password,
            onValueChange = viewModel::update_password,
            leadingIcon = {
                Icon(
                    painter = rememberVectorPainter(image = Icons.Outlined.Lock),
                    contentDescription = null
                )
            },
            visualTransformation = PasswordVisualTransformation(),
            placeholder = {
                Text(text = stringResource(id = R.string.enter_password))
            }
        )

        StyledButton(
            onClick = { viewModel.register() },
            modifier = Modifier.padding(30.dp)
        ) {
            Text(
                text = stringResource(id = R.string.register)
            )
        }
        Text(
            text = stringResource(id = R.string.already_have_an_account),
            modifier = Modifier.clickable {
                onNavigateTo(Screen.Login)
            }
        )
    }
}