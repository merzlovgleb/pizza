package ru.mai.base.pizza.presentation.menu.user.auth

import ru.mai.base.pizza.presentation.menu.user.auth.step.AuthenticationStep
import ru.mai.base.pizza.presentation.menu.user.auth.step.RegistrationStep

object CreateAuthMenuItems {
    fun printPrompt(step: Any) {
        println()
        println(
            "== ${step.javaClass.simpleName.replace("State", "")}: ${
                when (step) {
                    is RegistrationStep -> step.description
                    is AuthenticationStep -> step.description
                    else -> ""
                }
            } ==",
        )
        print("> ")
    }
}
