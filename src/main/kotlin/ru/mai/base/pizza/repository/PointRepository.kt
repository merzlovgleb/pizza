package ru.mai.base.pizza.repository

import jakarta.persistence.EntityManager
import jakarta.persistence.PersistenceContext
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional
import ru.mai.base.pizza.domain.Address
import ru.mai.base.pizza.domain.Point
import java.sql.SQLException
import java.util.*

@Repository
class PointRepository(
    @field:PersistenceContext
    private val em: EntityManager
) {
    private val logger = LoggerFactory.getLogger(PointRepository::class.java)

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    fun save(point: Point) {
        try {
            em.merge(point)
            em.flush()

        } catch (e: SQLException) {
            logger.error(e.message, e)
        }
    }

    @Transactional(readOnly = true)
    fun findAll(): List<Point> {
        val query = em.createQuery("select p from Point p", Point::class.java)

        return query.resultList.map { it as Point }
    }

    fun findById(addressFromId: UUID): Point? {
        val query = em.createQuery("from Point a where a.id = :addressFromId", Point::class.java)

        return query.resultList.firstOrNull()
    }

}