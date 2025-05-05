package ru.mai.base.pizza.domain

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "orders", schema = "public")
class Order(
    @field:Id
    @field:SequenceGenerator(name = "order_ids_sec_gen", sequenceName = "orders_id_seq", allocationSize = 1)
    @field:GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "order_ids_sec_gen")
    @field:Column(name = "id", nullable = false)
    var id: Long? = null,

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "owner_id")
    var owner: User? = null,

    @field:ColumnDefault("now()")
    @field:Column(name = "created_at")
    var createdAt: LocalDateTime? = null,

    @field:ColumnDefault("now()")
    @field:Column(name = "updated_at")
    var updatedAt: LocalDateTime? = null,

    @field:Column(name = "cost", nullable = false, precision = 10, scale = 2)
    var cost: BigDecimal? = null,

    @field:ManyToOne(fetch = FetchType.LAZY, optional = false)
    @field:JoinColumn(name = "address_from", nullable = false)
    var addressFrom: Point? = null,

    @field:ManyToOne(fetch = FetchType.LAZY, optional = false)
    @field:JoinColumn(name = "address_to", nullable = false)
    var addressTo: Address? = null,

    @field:Column(name = "planned_time_to_delivery")
    var plannedTimeToDelivery: LocalDateTime? = null,

    @field:Enumerated(value = EnumType.STRING)
    var status: OrderStatus? = OrderStatus.CREATED,
) {
    enum class OrderStatus {
        CREATED,
        CONFIRMED,
        IN_WORK,
        DELIVERING,
        DONE,
        CANCELLED_BY_CLIENT,
        CANCELLED_BY_POINT,
    }
}