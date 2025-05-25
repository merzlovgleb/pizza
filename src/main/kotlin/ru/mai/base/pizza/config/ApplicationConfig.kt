package ru.mai.base.pizza.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder

@Configuration
class ApplicationConfig {
    @Bean("bcrypt")
    fun passwordEncoder(): PasswordEncoder = BCryptPasswordEncoder()

    @Bean("argon2")
    fun passwordEncoder2(): PasswordEncoder =
        Argon2PasswordEncoder(
            12,
            40,
            2,
            4096,
            2,
        )
}
