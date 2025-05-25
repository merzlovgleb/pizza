package ru.mai.base.pizza.presentation.menu.user.auth

import ru.mai.base.pizza.domain.User

class AuthContext {
    var username: String = ""
    var rawPassword: String = ""
    var email: String = ""

    lateinit var loginUsername: String
    lateinit var loginPassword: String

    var registeredUser: User? = null
    var authenticatedUser: User? = null

    val messages: StringBuilder = StringBuilder()
}
