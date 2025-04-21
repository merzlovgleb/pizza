package ru.mai.base.pizza.domain

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import java.math.BigDecimal
import java.util.*

@Entity
@Table(name = "point_items", schema = "public")
class PointItem {
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    @field:Column(name = "id", nullable = false)
    var id: UUID? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "point_id")
    var point: Point? = null

    @field:ManyToOne(fetch = FetchType.LAZY, optional = false)
    @field:JoinColumn(name = "item_id", nullable = false)
    var item: Item? = null

    @field:Column(name = "item_price", nullable = false, precision = 10, scale = 2)
    var itemPrice: BigDecimal? = null

    @field:Column(name = "available_amount")
    var availableAmount: Int? = 0

    @Column(name = "available_on_point")
    var availableOnPoint: Boolean? = true
}