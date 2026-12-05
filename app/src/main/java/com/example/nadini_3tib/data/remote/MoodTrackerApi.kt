package com.example.nadini_3tib.data.remote

import com.example.nadini_3tib.data.model.MoodTrackerModel
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST

interface MoodTrackerApi {

    @Headers(
        "Prefer: return=representation",
        "Content-Type: application/json"
    )
    @POST("rest/v1/mood_tracker")
    suspend fun simpanMood(
        @Header("apikey") apiKey: String,
        @Body mood: MoodTrackerModel
    ): Response<List<MoodTrackerModel>>
}