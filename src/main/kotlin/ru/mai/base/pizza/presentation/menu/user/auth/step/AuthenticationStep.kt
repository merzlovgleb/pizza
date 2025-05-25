package ru.mai.base.pizza.presentation.menu.user.auth.step

enum class AuthenticationStep(
    val description: String,
) {
    ENTER_USERNAME("Введите логин"),
    ENTER_PASSWORD("Введите пароль"),
}
