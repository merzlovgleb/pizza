package ru.mai.base.pizza.presentation.menu.user.auth.states

import org.springframework.stereotype.Component
import ru.mai.base.pizza.presentation.menu.State
import ru.mai.base.pizza.presentation.menu.user.auth.AuthContext
import ru.mai.base.pizza.presentation.menu.user.auth.step.AuthenticationStep
import ru.mai.base.pizza.presentation.menu.user.auth.dto.LoginDto
import ru.mai.base.pizza.services.AuthService

@Component
class LoginState(
    private val authService: AuthService,
) : State<AuthContext> {
    private var step = AuthenticationStep.ENTER_USERNAME

    override fun showMenu(context: AuthContext) {
        println()
        println("== Авторизация: ${step.description} ==")
        print("> ")
    }

    override fun handleInput(
        input: String,
        context: AuthContext,
    ): State<AuthContext>? {
        when (step) {
            AuthenticationStep.ENTER_USERNAME -> {
                context.loginUsername = input.trim()
                if (context.loginUsername.isEmpty()) return retry("Логин не может быть пустым", context)
                step = AuthenticationStep.ENTER_PASSWORD
            }

            AuthenticationStep.ENTER_PASSWORD -> {
                context.loginPassword = input
                // Пытаемся аутентифицировать
                val dto = LoginDto(context.loginUsername, context.loginPassword)
                val user =
                    try {
                        authService.authenticateUser(dto)
                    } catch (e: Exception) {
                        step = AuthenticationStep.ENTER_USERNAME
                        return retry(e.message ?: "Ошибка входа", context)
                    }
                context.authenticatedUser = user
                println("\n✅ Успешный вход! Добро пожаловать, ${user.fullName} (ID=${user.id})")
                return null
            }
        }
        return this
    }

    private fun retry(
        message: String,
        context: AuthContext,
    ): State<AuthContext> {
        println("Ошибка: $message. Начните ввод заново.")
        return this
    }
}
