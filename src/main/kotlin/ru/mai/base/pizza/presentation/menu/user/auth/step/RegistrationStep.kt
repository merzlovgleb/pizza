package ru.mai.base.pizza.presentation.menu.user.auth.step

enum class RegistrationStep(
    val description: String,
) {
    ENTER_USERNAME("Введите логин"),
    ENTER_EMAIL("Введите email"),
    ENTER_PASSWORD("Введите пароль"),
    CONFIRM_PASSWORD("Подтвердите пароль"),
}
