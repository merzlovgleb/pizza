// src/main/kotlin/ru/mai/base/pizza/presentation/menu/orders/OrdersContext.kt
package ru.mai.base.pizza.presentation.menu.orders

import ru.mai.base.pizza.domain.Order
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.UUID


class OrdersContext {
    // Для истории
    var lastOrders: List<Order> = emptyList()
    var filteredOrders: List<Order> = emptyList()

    // Для создания заказа
    var ownerEmail: String = ""
    var cost: BigDecimal = BigDecimal.ZERO
    var addressFromId: UUID = UUID.randomUUID()
    var addressToId: UUID = UUID.randomUUID()
    lateinit var plannedTimeToDelivery: LocalDateTime
}