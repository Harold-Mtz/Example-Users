package com.example.exampleusers.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    val baseURL : String = "https://harold.com/api/v3/"

    val MiRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(baseURL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val API : ApiUsers by lazy{
        MiRetrofit.create(ApiUsers::class.java)
    }
}