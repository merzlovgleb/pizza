package ru.mai.base.pizza.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import ru.mai.base.pizza.domain.Point
import java.util.*

@Repository
interface PointRepository2 : JpaRepository<Point, UUID> {
}