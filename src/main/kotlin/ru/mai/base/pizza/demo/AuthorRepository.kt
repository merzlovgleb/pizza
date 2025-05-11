package ru.mai.base.pizza.demo

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface AuthorRepository : JpaRepository<Author, Long> {
    @Query("select a from Author a join fetch a.books b")
    fun findAllWithOutNProblem(): List<Author>
}
