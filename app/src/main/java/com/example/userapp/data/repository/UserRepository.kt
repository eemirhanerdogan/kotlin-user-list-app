package com.example.userapp.data.repository

import com.example.userapp.data.remote.RetrofitInstance

class UserRepository {
    suspend fun getUsers() = RetrofitInstance.api.getUsers()
}