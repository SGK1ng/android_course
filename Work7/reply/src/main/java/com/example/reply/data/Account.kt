package com.example.reply.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Account(
    val id: Long,
    @param:StringRes val firstName: Int,
    @param:StringRes val lastName: Int,
    @param:StringRes val email: Int,
    @param:DrawableRes val avatar: Int
)
