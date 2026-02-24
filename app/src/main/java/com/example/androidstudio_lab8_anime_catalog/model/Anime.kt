package com.example.androidstudio_lab8_anime_catalog.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Anime (
    @StringRes val titleResourceId: Int,
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int
)