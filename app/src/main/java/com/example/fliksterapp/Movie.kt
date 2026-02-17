package com.example.fliksterapp

import com.google.gson.annotations.SerializedName

class Movie {
    @JvmField
    @SerializedName("title")
    var title: String? = null

    @JvmField
    @SerializedName("overview")
    var overview: String? = null

    @SerializedName("poster_path")
    var posterPath:String? = null

    val fullPosterUrl:String? get() = posterPath?.let{
        "https://image.tmdb.org/t/p/w500/$it"
    }
}