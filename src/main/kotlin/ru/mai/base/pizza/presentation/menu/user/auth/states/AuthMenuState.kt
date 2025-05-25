package ru.mai.base.pizza.presentation.menu.user.auth.states

import org.springframework.stereotype.Component
import ru.mai.base.pizza.presentation.menu.State
import ru.mai.base.pizza.presentation.menu.user.auth.AuthContext

@Component
class AuthMenuState(
    private val registerState: RegisterState,
    private val loginState: LoginState,
) : State<AuthContext> {
    override fun showMenu(context: AuthContext) {
        println(
            """
            == Меню пользователя ==
            1) Регистрация
            2) Вход
            0) Назад
            """.trimIndent(),
        )
        print("Ваш выбор: ")
    }

    override fun handleInput(
        input: String,
        context: AuthContext,
    ): State<AuthContext>? =
        when (input.trim()) {
            "1" -> registerState
            "2" -> loginState
            "0" -> null
            else -> {
                println("Неверная команда! Введите 0, 1 или 2.")
                this
            }
        }
}
