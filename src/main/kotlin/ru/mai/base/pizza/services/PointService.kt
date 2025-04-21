package ru.mai.base.pizza.services

import org.springframework.stereotype.Service
import ru.mai.base.pizza.domain.Point
import ru.mai.base.pizza.repository.PointRepository

@Service
data class PointService(
    private val repo: PointRepository
) {
    fun save(p: Point) = repo.save(p)

    fun findAll() = repo.findAll()
}