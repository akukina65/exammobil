//package com.example.exam99.screens
//
//import androidx.compose.material3.AlertDialog
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextButton
//import androidx.compose.runtime.Composable
//import com.example.exam99.domain.model.Product
//
//@Composable
//fun DeletScreen(product: Product?,
//                onDismass: () -> Unit,
//                onConfirm:()->Unit)
//{
//    if(product!=null)
//    {
//        AlertDialog(onDismissRequest = onDismass,
//            title = { Text("Удалить")},
//            confirmButton = {
//                TextButton(onClick = {
//                    onConfirm()
//                    onDismass()
//                }) {
//                    Text("Да")
//                }
//            },
//            dismissButton = {
//                TextButton(onClick = onDismass) {
//                    Text("Нет")
//                }
//            })
//    }
//}