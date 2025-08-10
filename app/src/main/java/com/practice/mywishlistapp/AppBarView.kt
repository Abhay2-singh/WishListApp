package com.practice.mywishlistapp

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBarView(title: String) {
    TopAppBar(
        title = { Text(title) }
    )
}