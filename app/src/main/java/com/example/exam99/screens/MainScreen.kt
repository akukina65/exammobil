package com.example.exam99.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.traceEventEnd
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.exam99.R
import com.example.exam99.domain.model.Product
import com.example.exam99.viewmodel.ProductViewModel

@Composable
fun MainScreen(navController: NavController, viewModel: ProductViewModel = hiltViewModel())
{
    val products = viewModel.filter.value

    val error = viewModel.error.value
    val loading = viewModel.loading.value
    val isSuccess = viewModel.isSuccess.value

    LaunchedEffect(Unit) {
        viewModel.loadProduct()
    }


    Column (modifier = Modifier
        .fillMaxSize()
        .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){

        Spacer(Modifier.height(20.dp))


        Column (modifier = Modifier.fillMaxWidth()
        ){

            Text("Каталог фильмов:",
                color = Color(0xFF17418C
                ),
                fontWeight = FontWeight.Normal)
        }



        if(error!=null)
        {
            Text(text = error,
                color = MaterialTheme.colorScheme.error)
        }
        if(loading)
        {
            CircularProgressIndicator(Modifier.size(20.dp))
        }
        if(products.isEmpty())
        {
            Text("Список пуст")
        }
        else{
            LazyColumn (verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)){

                items(products){ pro->

                    Simpleproduct(product = pro,navController)
                    Box(
                        modifier = Modifier

                            .fillMaxWidth()    // ← занимает всю ширину
                            .height(2.dp)      // ← задаем высоту (толщину)
                            .background(Color(0xFF4CBBBF)) // ← цвет
                    )
                    }
                }

            }
        }

    }


@Composable
fun Simpleproduct(product: Product, navController: NavController) {


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .clickable {
                    // При клике передаем ВСЕ данные продукта
                    navController.navigate("edit/${product.id}/${product.title}/${product.description}/${product.ratingKinoPoisk}/${product.ratingIMDB}/${product.genre}/${product.country}/${product.director}")
                },

            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {


            Image(painter = painterResource(R.drawable.vedro),
                contentDescription = "Ведро",
                modifier = Modifier.size(25.dp))



            Image(painter = painterResource(id = R.drawable.lo),
                contentDescription = "Фильм",
                modifier = Modifier.size(90.dp))
            // Название фильма (слева)
            Text(
                text = product.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF17418C)


            )



            // Звездочка и рейтинг (справа)
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Звездочка
                Image(painter = painterResource(R.drawable.start1),
                    contentDescription = "Звезда",
                    modifier = Modifier.size(23.dp))

                Spacer(Modifier.width(8.dp))

                // Рейтинг
                Text(
                    text = ("${product.ratingKinoPoisk}"),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Blue
                )
            }
        }

}