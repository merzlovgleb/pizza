package ru.mai.base.pizza.domain

import jakarta.persistence.*
import java.math.BigDecimal

@Entity
@Table(name = "order_items", schema = "public")
class OrderItem {
    @field:EmbeddedId
    var id: OrderItemId? = null

    @field:MapsId("orderId")
    @field:ManyToOne(fetch = FetchType.LAZY, optional = false)
    @field:JoinColumn(name = "order_id", nullable = false)
    var order: Order? = null

    @field:MapsId("itemId")
    @field:ManyToOne(fetch = FetchType.LAZY, optional = false)
    @field:JoinColumn(name = "item_id", nullable = false)
    var item: Item? = null

    @field:Column(name = "price", nullable = false, precision = 10, scale = 2)
    var price: BigDecimal? = null
}