package ru.mai.base.pizza.repository

import jakarta.persistence.EntityManager
import jakarta.persistence.PersistenceContext
import jakarta.persistence.criteria.CriteriaBuilder
import jakarta.persistence.criteria.CriteriaQuery
import jakarta.persistence.criteria.Predicate
import jakarta.persistence.criteria.Root
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional
import ru.mai.base.pizza.domain.User
import java.sql.SQLException
import java.time.LocalDate

@Repository
data class UserRepository(
    @field:PersistenceContext
    private val em: EntityManager
) {
    private val logger = LoggerFactory.getLogger(UserRepository::class.java)

    @Transactional
    fun save(user: User): User? {
        var savedUser: User? = null
        try {
            savedUser = em.merge(user)
            em.flush()
        } catch (ex: SQLException) {
            logger.error(ex.message, ex)
        }
        return savedUser!!
    }

    @Transactional(readOnly = true)
    fun findById(id: Long): User? {
        val user = em.find(User::class.java, id)

        return user
    }

    @Transactional(readOnly = true)
    fun findByEmail(email: String): User? {
        val query = em.createQuery(
            """
                select u from User u where u.email = :email
            """.trimIndent()
        )

        query.setParameter("email", email)

        return query.resultList
            .map { it as User }
            .toMutableList()
            ?.first()
    }

    fun findByBirthDate(birthDate: LocalDate): MutableList<User>? {
        val cb: CriteriaBuilder = em.criteriaBuilder
        val query: CriteriaQuery<User> = cb.createQuery(User::class.java)
        val root: Root<User> = query.from(User::class.java)

        val predicate: Predicate = cb.equal(root.get<LocalDate>("birthDate"), birthDate)

        val where = query.select(root).where(predicate)

        return em.createQuery(where).resultList.map { it as User }.toMutableList()
    }
}