package ru.mai.base.pizza.presentation.menu.user.auth.dto

data class LoginDto(
    val email: String,
    val rawPassword: String
)