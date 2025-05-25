package ru.mai.base.pizza.config

import org.springframework.stereotype.Component
import ru.mai.base.pizza.domain.User
import java.util.concurrent.CopyOnWriteArrayList

@Component
class AuthorizationHolder {
    private val authorizations = CopyOnWriteArrayList<User>()

    //    @Synchronized
    fun addAuthorization(user: User) {
        synchronized(this) {
            if (checkAuthorization(user)) throw IllegalArgumentException("User already exists")

            authorizations.add(user)
        }
    }

    @Synchronized
    fun checkAuthorization(user: User): Boolean = authorizations.contains(user)

    @Synchronized
    fun getAuthorization(email: String): User? =
        authorizations
            .find { it.email == email }
}
