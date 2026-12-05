package com.example.nadini_3tib.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object MoodTrackerClient {

    val api: MoodTrackerApi by lazy {
        Retrofit.Builder()
            .baseUrl(SupabaseConfig.SUPABASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MoodTrackerApi::class.java)
    }
}
