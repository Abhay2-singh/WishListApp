package com.practice.mywishlistapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun HomeScreen(viewModel: WishViewModel) {
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            AppBarView("WishList")
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") })
            OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") })
            Button(onClick = {
                if (title.isNotBlank() && desc.isNotBlank()) {
                    viewModel.addWish(title, desc)
                    title = ""
                    desc = ""
                }
            }, modifier = Modifier.padding(top = 8.dp)) {
                Text("Add Wish")
            }

            LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
                items(viewModel.wishList.size) { index ->
                    WishItemRow(item = viewModel.wishList[index], onDelete = { viewModel.removeWish(it) })
                }
            }
        }
    }
}