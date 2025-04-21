package ru.mai.base.pizza.domain

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes

@Entity
@Table(name = "items", schema = "public")
class Item {
    @field:Id
    @field:SequenceGenerator(
        name = "item_ids_sec_gen",
        sequenceName = "items_id_seq",
        initialValue = 0,
        allocationSize = 1
    )
    @field:GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "item_ids_seq_gen")
    @field:Column(name = "id", nullable = false)
    var id: Long? = null

    @Column(name = "title", nullable = false, length = 100)
    var title: String? = null

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "metadata", nullable = false)
    var metadata: Map<String, Any>? = null
}