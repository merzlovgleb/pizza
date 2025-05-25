package ru.mai.base.pizza.services

import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import ru.mai.base.pizza.config.AuthorizationHolder
import ru.mai.base.pizza.domain.User
import ru.mai.base.pizza.presentation.menu.user.auth.dto.CreateUserDto
import ru.mai.base.pizza.presentation.menu.user.auth.dto.LoginDto

@Service
class AuthService(
    @Qualifier("bcrypt")
    private val passwordEncoder: PasswordEncoder,
    private val userService: UserService,
    private val authorizationHolder: AuthorizationHolder
) {
    fun registerUser(dto: CreateUserDto): User {
        userService.findByEmail(dto.email)?.let {
            throw RuntimeException("This user already exists")
        }

        val encodedPassword = passwordEncoder.encode(dto.password)

        val user =
            User(
                fullName = dto.fullName,
                email = dto.email,
                birthDate = dto.birthDate,
                phone = dto.phone,
                password = encodedPassword,
            )

        userService.save(user)

        return user
    }

    /*
        41-43 строка - этап индентификации, то есть определение того, что такой человек вообще есть
        на 52 должна быть авторизация
     */
    fun authenticateUser(dto: LoginDto): User {
        val user =
            userService.findByEmail(dto.email)
                ?: throw RuntimeException("This user doesn't exists")

        if (
            passwordEncoder.matches(
                dto.rawPassword,
                user.password,
            )
        ) {
            authorizationHolder.addAuthorization(user)
            return user
        }

        throw RuntimeException("Некорректный логин/пароль")
    }
}
