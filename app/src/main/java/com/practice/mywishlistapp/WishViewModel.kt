package com.practice.mywishlistapp

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.practice.mywishlistapp.data.WishItem

class WishViewModel : ViewModel() {
    private var currentId = 0
    var wishList = mutableStateListOf<WishItem>()
        private set

    fun addWish(title: String, description: String) {
        wishList.add(WishItem(currentId++, title, description))
    }

    fun removeWish(id: Int) {
        wishList.removeAll { it.id == id }
    }
}