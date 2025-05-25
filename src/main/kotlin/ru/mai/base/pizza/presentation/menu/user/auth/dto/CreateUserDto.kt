package ru.mai.base.pizza.presentation.menu.user.auth.dto

import java.time.LocalDate

data class CreateUserDto(
    val fullName: String,
    val password: String,
    val email: String,
    val birthDate: LocalDate,
    val phone: String?
) {

}
