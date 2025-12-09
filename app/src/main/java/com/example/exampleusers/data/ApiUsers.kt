package com.example.exampleusers.data

import com.example.exampleusers.responses.UserResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiUsers {
    @GET("user/{year}/{month}")
    suspend fun getUsers(@Path("year")year: Int, @Path("month")month: Int): UserResponse
}