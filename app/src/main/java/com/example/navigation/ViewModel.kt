package com.example.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ViewModel(private val dao: UserDao): ViewModel() {

    val user = dao.getUserName()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                null)

    fun saveUsername(name: String){
        viewModelScope.launch {
            dao.saveUser(UserEntity(username = name))
        }
    }
}