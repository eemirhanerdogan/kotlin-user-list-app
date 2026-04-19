package com.example.userapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.userapp.data.model.User
import com.example.userapp.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val repository = UserRepository()

    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()

    private var allUsers: List<User> = emptyList()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        fetchUsers()
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        filterUsers()
    }

    fun fetchUsers() {
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            try {
                val users = repository.getUsers()
                allUsers = users
                filterUsers()
            } catch (e: Exception) {
                _uiState.value = UserUiState.Error(
                    e.message ?: "Bilinmeyen bir hata oluştu"
                )
            }
        }
    }

    private fun filterUsers() {
        val query = _searchQuery.value.trim()

        val filteredUsers = if (query.isEmpty()) {
            allUsers
        } else {
            allUsers.filter {
                it.name.contains(query, ignoreCase = true) ||
                        it.email.contains(query, ignoreCase = true)
            }
        }

        _uiState.value = UserUiState.Success(filteredUsers)
    }
}