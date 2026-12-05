package com.example.nadini_3tib.data.remote

import com.example.nadini_3tib.data.entity.KonsultasiEntity
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Query

interface SupabaseApi {

    @Headers(
        "apikey: ${SupabaseConfig.SUPABASE_API_KEY}",
        "Content-Type: application/json",
        "Prefer: return=representation"
    )
    @GET("rest/v1/tenaga_profesional")
    suspend fun getTenagaProfesional(
        @Query("select") select: String = "*",
        @Query("kategori") kategori: String? = null
    ): Response<List<KonsultasiEntity>>

    @Headers(
        "apikey: ${SupabaseConfig.SUPABASE_API_KEY}",
        "Content-Type: application/json",
        "Prefer: return=representation"
    )
    @POST("rest/v1/tenaga_profesional")
    suspend fun tambahTenagaProfesional(
        @Body data: KonsultasiEntity
    ): Response<List<KonsultasiEntity>>
}