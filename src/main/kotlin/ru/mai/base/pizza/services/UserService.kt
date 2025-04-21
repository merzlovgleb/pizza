package ru.mai.base.pizza.services

import org.springframework.stereotype.Service
import ru.mai.base.pizza.domain.User
import ru.mai.base.pizza.repository.UserRepository
import java.time.LocalDate

@Service
data class UserService(
    private val repo: UserRepository
) {
    fun save(user: User) = repo.save(user)

    fun findById(id: Long) = repo.findById(id)

    fun findByEmail(email: String) = repo.findByEmail(email)

    fun findByBirthDate(birthDate: LocalDate) = repo.findByBirthDate(birthDate)
}