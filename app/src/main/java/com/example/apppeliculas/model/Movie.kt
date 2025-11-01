package com.example.apppeliculas.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Movie(
    val name: String,
    val imageUrl: String
) : Parcelable