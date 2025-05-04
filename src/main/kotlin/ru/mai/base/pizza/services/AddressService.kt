package ru.mai.base.pizza.services

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service
import ru.mai.base.pizza.domain.Address
import ru.mai.base.pizza.domain.Point
import ru.mai.base.pizza.repository.AddressRepository
import java.util.*

@Service
data class AddressService(
    private val repo: AddressRepository
) {
    fun save(a: Address): Address? = repo.save(a)

    fun findById(id: UUID) = repo.findById(id)
}