package com.example.exampleusers.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.exampleusers.UiState.UserUiState
import com.example.exampleusers.data.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class UserViewModel: ViewModel() {
    private var _user : MutableStateFlow<UserUiState> = MutableStateFlow(UserUiState())
    var user : StateFlow<UserUiState> = _user.asStateFlow()

    private var repository: UserRepository = UserRepository()

    fun onYearChange(newYear: String) {
        if (newYear.all { it.isDigit() }) {
            _user.update { it.copy(year = newYear.toIntOrNull() ?: 0) }
        }
    }

    fun onMonthChange(newMonth: String) {
        if (newMonth.all { it.isDigit() }) {
            _user.update { it.copy(month = newMonth.toIntOrNull() ?: 0) }
        }
    }

    fun getUsers(){
        viewModelScope.launch {
            try {
                val currentYear = _user.value.year
                val currentMonth = _user.value.month

                val response = repository.getUser(currentYear, currentMonth)
                _user.update { it.copy(userList = response.users) }
            } catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
}