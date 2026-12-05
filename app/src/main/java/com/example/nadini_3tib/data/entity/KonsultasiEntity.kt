package com.example.nadini_3tib.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "konsultasi")
data class KonsultasiEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nama: String,
    val pesan: String,

    @SerializedName("avatar_url")
    val avatarUrl: String,

    val kategori: String,
    val distance: String,

    @SerializedName("travel_time")
    val travelTime: String
)