package com.example.mycity.model

import androidx.annotation.StringRes

data class Category(val id: String, @param:StringRes val title: Int)
data class Place(val id: String, val categoryId: String, @param:StringRes val title: Int, @param:StringRes val description: Int)
