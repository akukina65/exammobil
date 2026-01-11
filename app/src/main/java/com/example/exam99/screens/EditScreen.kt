package com.example.exam99.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.exam99.R
import com.example.exam99.viewmodel.EditViewModel

@Composable
fun EditScreen(navController: NavController, viewModel: EditViewModel = hiltViewModel())
{
    val productname by viewModel.productname
    val description by viewModel.description
    val ratingKinoPoisk by viewModel.ratingKinoPoisk
    val ratingIMDB by viewModel.ratingIMDB
    val genre by viewModel.genre
    val country by viewModel.country
    val director by viewModel.director

    val loading by viewModel.loading
    val error by viewModel.error
    val isSuccess by viewModel.isSuccess

    LaunchedEffect(isSuccess) {
        if(isSuccess)
        {
            navController.popBackStack()
        }
    }

    Column (modifier = Modifier
        .fillMaxSize()
        .padding(20.dp)
        .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally){

        Spacer(Modifier.height(20.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Наименование")
        }
        OutlinedTextField(value = productname,
            onValueChange = {viewModel.updateproducctname(it)},
            //label = { Text("наименование")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
                .width(IntrinsicSize.Min),
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            ))

        Spacer(Modifier.height(20.dp))
        Image(painter = painterResource(R.drawable.lo), contentDescription = "рисунок")

        Spacer(Modifier.height(20.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Описание")
        }
        OutlinedTextField(value = description,
            onValueChange = {viewModel.updatedescription(it)},
            //label = { Text("описание")},
            singleLine = false,
            modifier = Modifier.fillMaxWidth()
                .width(IntrinsicSize.Min),
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            ))

        Spacer(Modifier.height(20.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Рейтинг")
        }
        OutlinedTextField(value = ratingKinoPoisk,
            onValueChange = {viewModel.updateyear(it)},
            //label = { Text("год")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
                .width(IntrinsicSize.Min),
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            )
        )

        Spacer(Modifier.height(20.dp))


        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Рейтинг")
        }
        OutlinedTextField(value = ratingIMDB,
            onValueChange = {viewModel.updateratingIMDB(it)},
            //label = { Text("Рейтинг")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
                .width(IntrinsicSize.Min),
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            ))

        Spacer(Modifier.height(20.dp))

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically)
        {
           // horizontalArrangement = Arrangement.Start,
          //  verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text("Жанр")
            }
            OutlinedTextField(
                value = genre,
                onValueChange = { viewModel.updategenre(it) },
                //label = { Text("Жанр")},
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
                    .width(IntrinsicSize.Min),
                shape = MaterialTheme.shapes.medium,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                    unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
                )
            )
        }
            Spacer(Modifier.height(20.dp))
        Row(modifier = Modifier.fillMaxWidth())
        {
            Column {
                Text("Страна")
            }

            OutlinedTextField(
                value = country,
                onValueChange = { viewModel.updatecountry(it) },
                //label = { Text("Страна")},
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
                    .width(IntrinsicSize.Min),
                shape = MaterialTheme.shapes.medium,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                    unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
                )
            )
        }
            Spacer(Modifier.height(20.dp))

        Row(modifier = Modifier.fillMaxWidth())
        {
            Column {
                Text("Режисер")
            }

            OutlinedTextField(
                value = director,
                onValueChange = { viewModel.updatedirector(it) },
                //label = { Text("Режисер")},
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                    unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
                )
            )
        }
            Spacer(Modifier.height(20.dp))




        if(error!=null)
        {
            Text(text = error!!,
                color = MaterialTheme.colorScheme.error)
        }

        Button(onClick = {viewModel.updateproduct()},
            modifier = Modifier.fillMaxWidth()) {

            if(loading)
            {
                CircularProgressIndicator(Modifier.height(20.dp))
            }
            else{

                Text("Сохранить")
            }
        }
    }

}
