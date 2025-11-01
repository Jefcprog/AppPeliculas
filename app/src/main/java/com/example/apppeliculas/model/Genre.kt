package com.example.apppeliculas.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Genre(
    val name: String,
    val movies: List<Movie>
) : Parcelable