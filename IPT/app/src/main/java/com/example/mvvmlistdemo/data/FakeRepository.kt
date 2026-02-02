package com.example.mvvmlistdemo.data

import android.graphics.Color
import com.example.mvvmlistdemo.model.Product
import com.example.mvvmlistdemo.model.User

class FakeRepository {

    fun getUsers(): List<User> = listOf(
        User(1, "Haiko Meyer", "Product Designer", Color.parseColor("#FF6F61")),
        User(2, "Amelia Chen", "Android Engineer", Color.parseColor("#5C6BC0")),
        User(3, "Liam Patel", "QA Analyst", Color.parseColor("#26A69A")),
        User(4, "Sofia Rossi", "Project Manager", Color.parseColor("#FFA726"))
    )

    fun getProducts(): List<Product> = listOf(
        Product(1, "Aurora Headphones", "Audio", 89.99, Color.parseColor("#7E57C2")),
        Product(2, "Nimbus Backpack", "Travel", 59.50, Color.parseColor("#29B6F6")),
        Product(3, "PixelCraft Notebook", "Stationery", 12.30, Color.parseColor("#FFCA28")),
        Product(4, "Lumen Desk Lamp", "Home", 34.99, Color.parseColor("#66BB6A"))
    )
}


