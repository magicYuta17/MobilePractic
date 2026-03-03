package com.example.mymobilepractic.data.model

data class ChangePasswordRequest(
    val email: String,
    val newPassword: String
)
