package com.buut.catfact.data.remote

import com.buut.catfact.data.remote.model.FactDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("fact")
    suspend fun getFact(
        @Query("limit") limit: Int,
        @Query("max_length") maxLength: Int
    ): FactDto
}