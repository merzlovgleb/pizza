package ru.mai.base.pizza.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import ru.mai.base.pizza.domain.Address
import ru.mai.base.pizza.domain.Point
import java.util.*

@Repository
interface PointRepository2 : JpaRepository<Point, UUID> {
    fun findAllByAddress(address: Address): List<Point>

    @Query(
        """
        select p from Point p where
        p.address.id not in ?1
        and p.address.value = ?2
"""
    )
    fun findWhereAddressIdsInAndValueIs(
        ids: Collection<UUID>,
        value: String,
    ): Point
}