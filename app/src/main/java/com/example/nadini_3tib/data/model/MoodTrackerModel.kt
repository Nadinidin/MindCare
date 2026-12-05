package com.example.nadini_3tib.data.model

import com.google.gson.annotations.SerializedName

data class MoodTrackerModel(

    @SerializedName("nama_pengguna")
    val namaPengguna: String,

    @SerializedName("mood")
    val mood: String,

    @SerializedName("catatan")
    val catatan: String,

    @SerializedName("pemicu")
    val pemicu: String
)
