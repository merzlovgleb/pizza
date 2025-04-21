package ru.mai.base.pizza.repository

import jakarta.persistence.EntityManager
import jakarta.persistence.PersistenceContext
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional
import ru.mai.base.pizza.domain.Address
import java.sql.SQLException
import java.util.*

@Repository
class AddressRepository(
    @field:PersistenceContext
    private val em: EntityManager
) {
    private val logger = LoggerFactory.getLogger(AddressRepository::class.java)

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    fun save(address: Address): Address? {
        var addr: Address? = null
        try {
            addr = em.merge(address)
            em.flush()
        } catch (e: SQLException) {
            logger.error(e.message, e)
        }
        return addr
    }

    @Transactional(readOnly = true)
    fun findById(id: UUID): Address? {
        val address = em.find(Address::class.java, id)
        return address
    }

}