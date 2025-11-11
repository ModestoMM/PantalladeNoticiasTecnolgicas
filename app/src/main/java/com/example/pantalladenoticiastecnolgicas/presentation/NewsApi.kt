package com.example.pantalladenoticiastecnolgicas.presentation

import retrofit2.http.GET
import com.example.pantalladenoticiastecnolgicas.data.model.NewsResponse
import retrofit2.http.Query

interface NewsApi {
    @GET("v2/everything")
    suspend fun getNews(
        @Query("domains") domains: String = "wsj.com",
        @Query("apiKey") apiKey: String = "4d5bef84f9644c06bfd5935f5318aaf9"
    ): NewsResponse
}