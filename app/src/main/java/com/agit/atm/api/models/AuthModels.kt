package com.agit.atm.api.models

data class LoginRequest(val email: String, val password: String)

data class LoginData(val user: UserData, val token: String)

data class UserData(
    val id: Int,
    val name: String,
    val email: String,
    val role: String
)
