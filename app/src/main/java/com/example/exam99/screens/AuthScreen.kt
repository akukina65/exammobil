package com.example.exam99.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.exam99.R
import com.example.exam99.viewmodel.AuthViewModel

@Composable
fun AuthScreen(navController: NavController, viewModel: AuthViewModel = hiltViewModel())
{
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val authsatate by viewModel.authdata
    val loading by viewModel.loading
    val error by viewModel.error


    LaunchedEffect(authsatate) {
        if(authsatate!=null)
        {
            navController.navigate("main")
            {
                popUpTo("login") {inclusive = true}
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize(),

        horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(80.dp))

        Image(painter = painterResource(id = R.drawable.lo),
        contentDescription = "Картинка",
        Modifier.size(160.dp)) }

    Column (modifier = Modifier
        .fillMaxSize()
        .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){




        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Логин",
                color = Color.Gray)
        }
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("Введите почту",
                color = Color.Gray) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            )
        )
        Spacer(Modifier.height(20.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Пароль",
                color = Color.Gray)
        }
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },

            placeholder = { Text("Введите пароль",
                color = Color.Gray) },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            )


        )
        Spacer(Modifier.height(50.dp))

        Button(onClick = {viewModel.login(email,password)},
            modifier = Modifier.fillMaxWidth()) {

            if(loading)
            {
                CircularProgressIndicator(Modifier.size(20.dp))
            }
            if(error!=null)
            {
                Text(text = error!!,
                    color = MaterialTheme.colorScheme.error)
            }
            else{
                Text("Войти")
            }
        }


    }
}