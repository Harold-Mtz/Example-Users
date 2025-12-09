package com.example.exampleusers.data

import com.example.exampleusers.responses.UserResponse
import java.time.Year

class UserRepository {
    var api : ApiUsers = RetrofitInstance.API

    suspend fun getUser(year: Int, month: Int): UserResponse {
        val response: UserResponse = api.getUsers(year, month)
        return response
    }
}