package ru.mai.base.pizza.presentation.menu.orders.dto

import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.UUID

data class CreateOrderDto(
    val ownerId: Long,
    val cost: BigDecimal,
    val addressFromId: UUID,
    val addressToId: UUID,
    val plannedTimeToDelivery: LocalDateTime
)
