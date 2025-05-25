package ru.mai.base.pizza.presentation.menu.user.auth

import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component
import ru.mai.base.pizza.presentation.menu.State
import ru.mai.base.pizza.presentation.menu.user.auth.states.AuthMenuState

@Component
class AuthMenuRunner(
    private val initialState: AuthMenuState,
) : CommandLineRunner {
    override fun run(vararg args: String?) {
        val context = AuthContext()
        var current: State<AuthContext>? = initialState
        while (current != null) {
            current.showMenu(context)
            val input = readlnOrNull() ?: ""
            current = current.handleInput(input, context)
        }
        println("Возвращаемся в главное меню...")
    }
}
