package com.example.exampleusers.UiState

import com.example.exampleusers.models.User

data class UserUiState(
    val userList: List<User> = emptyList(),
    val year: Int = 0,
    val month: Int = 0
)
