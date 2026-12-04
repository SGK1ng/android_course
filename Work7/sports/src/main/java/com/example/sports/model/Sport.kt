package com.example.sports.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Sport(
    val id: Int,
    @param:StringRes val titleResourceId: Int,
    @param:StringRes val subtitleResourceId: Int,
    val playerCount: Int,
    val olympic: Boolean,
    @param:DrawableRes val imageResourceId: Int,
    @param:DrawableRes val sportsImageBanner: Int,
    @param:StringRes val sportDetails: Int
)
