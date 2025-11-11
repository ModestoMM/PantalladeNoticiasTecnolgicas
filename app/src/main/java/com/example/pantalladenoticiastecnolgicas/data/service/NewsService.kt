package com.example.pantalladenoticiastecnolgicas.data.service

import com.example.pantalladenoticiastecnolgicas.data.model.Article
import com.example.pantalladenoticiastecnolgicas.presentation.NewsApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit

object NewsService {
    private const val BASE_URL = "https://newsapi.org/" // Cambia por tu URL de pruebas

    private val client = OkHttpClient.Builder()
        .callTimeout(30, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api: NewsApi = retrofit.create(NewsApi::class.java)

    suspend fun fetchArticles(): List<Article> {
        return api.getNews().articles
    }
}