package com.example.mymobilepractic.data.model

data class SignInResponse(
    val access_token: String,
    val user: UserDto
)

data class UserDto(
    val id: String
)
