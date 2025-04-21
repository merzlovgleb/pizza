package ru.mai.base.pizza.domain

import jakarta.persistence.*
import java.util.*

@Entity
@Table(name = "points", schema = "public")
data class Point(
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    @field:Column(name = "id", nullable = false)
    var id: UUID? = null,

    @field:Column(name = "title", nullable = false, length = 100)
    var title: String? = null,

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "address_id")
    var address: Address? = null,

    @field:Column(name = "is_open")
    var isOpen: Boolean? = true
) {

}