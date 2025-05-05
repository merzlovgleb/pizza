package ru.mai.base.pizza.repository

import jakarta.persistence.EntityManager
import jakarta.persistence.PersistenceContext
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Repository
import ru.mai.base.pizza.domain.Order

@Repository
class OrdersRepository(
    @PersistenceContext
    private val em: EntityManager
) {
    private val logger = LoggerFactory.getLogger(UserRepository::class.java)

    fun save(order: Order) {
        try {
            em.merge(order)
        } catch (e: Exception) {
            logger.error(e.message, e)
        }
    }

    fun findAll(): List<Order> {
        val query = em.createQuery("from Order", Order::class.java)

        return query.resultList
    }
}