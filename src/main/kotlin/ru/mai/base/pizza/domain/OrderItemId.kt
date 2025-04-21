package ru.mai.base.pizza.domain

import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import org.hibernate.Hibernate
import java.io.Serializable
import java.util.*

@Embeddable
class OrderItemId {
    @field:Column(name = "order_id", nullable = false)
    var orderId: Int? = null

    @field:Column(name = "item_id", nullable = false)
    var itemId: Int? = null
}