package com.example.exam99.screens

import android.provider.MediaStore
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.exam99.R
import com.example.exam99.viewmodel.CreateViweModel

@Composable
fun CreateScreen(navController: NavController, viweModel: CreateViweModel = hiltViewModel())
{
    val producname by viweModel.productname
    val description by viweModel.desciption
    val ratingKinoPoisk by viweModel.ratingKinoPoisk
    val ratingIMDB by viweModel.ratingIMDB
    val country by viweModel.country
    val director by viweModel.director
    val genre by viweModel.genre
    val loading by viweModel.loading
    val error by viweModel.error
    val isSuccess by viweModel.isSuccess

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
        OutlinedTextField(value = producname,
            onValueChange = {viweModel.updateproductname(it)},
            label = { Text("наименование")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            ))

        Spacer(Modifier.height(20.dp))


        Image(painter = painterResource(R.drawable.lo),
            contentDescription = "Картинка")

        OutlinedTextField(value = description,
            onValueChange = {viweModel.updatedescription(it)},
            label = { Text("описание")},
            singleLine = false,
            modifier = Modifier.fillMaxWidth(),
            //.heightIn(min = 56.dp, max = 200.dp),
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            ))

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(value = ratingKinoPoisk,
            onValueChange = {viweModel.updateyear(it)},
            label = { Text("год")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            ))

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(value = ratingIMDB,
            onValueChange = {viweModel.updatePoisMD(it)},
            label = { Text("Рейтинг")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            ))

        Spacer(Modifier.height(20.dp))


        OutlinedTextField(value = genre,
            onValueChange = {viweModel.updategenre(it)},
            label = { Text("Жанр")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            ))

        Spacer(Modifier.height(20.dp))


        OutlinedTextField(value = country,
            onValueChange = {viweModel.updatecountry(it)},
            label = { Text("Страна")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            ))

        Spacer(Modifier.height(20.dp))


        OutlinedTextField(value = director,
            onValueChange = {viweModel.updatecdirector(it)},
            label = { Text("Режисер")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4CBBBF), // синяя рамка при фокусе
                unfocusedBorderColor = Color(0xFF4CBBBF) // синяя рамка всегда
            ))

        Spacer(Modifier.height(20.dp))

        if(error!=null)
        {
            Text(text = error!!,
                color = MaterialTheme.colorScheme.error)
        }

        Button(onClick = {viweModel.createProduct()},
            modifier = Modifier.fillMaxWidth()) {

            if(loading)
            {
                CircularProgressIndicator(Modifier.height(20.dp))
            }
            else{
                Text("Создать")
            }
        }
    }
}