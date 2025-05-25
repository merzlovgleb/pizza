package ru.mai.base.pizza.presentation.menu.user.auth.states

import org.springframework.stereotype.Component
import ru.mai.base.pizza.presentation.menu.State
import ru.mai.base.pizza.presentation.menu.user.auth.AuthContext
import ru.mai.base.pizza.presentation.menu.user.auth.step.RegistrationStep
import ru.mai.base.pizza.presentation.menu.user.auth.dto.CreateUserDto
import ru.mai.base.pizza.services.AuthService

@Component
class RegisterState(
    private val authService: AuthService
) : State<AuthContext> {

    private var step = RegistrationStep.ENTER_USERNAME
    private var tempPassword: String = ""

    override fun showMenu(context: AuthContext) {
        println()
        println("== Регистрация: ${step.description} ==")
        print("> ")
    }

    override fun handleInput(input: String, context: AuthContext): State<AuthContext>? {
        when (step) {
            RegistrationStep.ENTER_USERNAME -> {
                context.username = input.trim().also {
                    if (it.isEmpty()) return retry("Логин не может быть пустым", context)
                }
                step = RegistrationStep.ENTER_EMAIL
            }

            RegistrationStep.ENTER_EMAIL -> {
                context.email = input.trim().also {
                    if (!it.contains("@")) return retry("Некорректный email", context)
                }
                step = RegistrationStep.ENTER_PASSWORD
            }

            RegistrationStep.ENTER_PASSWORD -> {
                tempPassword = input
                if (tempPassword.length < 6) return retry("Пароль должен быть не менее 6 символов", context)
                step = RegistrationStep.CONFIRM_PASSWORD
            }

            RegistrationStep.CONFIRM_PASSWORD -> {
                if (input != tempPassword) {
                    step = RegistrationStep.ENTER_PASSWORD
                    return retry("Пароли не совпадают, начните ввод пароля заново", context)
                }
                val hash = authService.hashPassword(tempPassword)
                val dto = CreateUserDto(context.username, hash, context.email)
                val user = try {
                    authService.registerUser(dto)
                } catch (e: Exception) {
                    return retry(e.message ?: "Ошибка регистрации", context)
                }
                context.registeredUser = user
                println("\n✅ Пользователь ${user.username} успешно зарегистрирован! ID=${user.id}")
                return null
            }
        }
        return this
    }

    private fun retry(message: String, context: AuthContext): State<AuthContext> {
        println("Ошибка: $message. Попробуйте ещё раз.")
        return this
    }
}