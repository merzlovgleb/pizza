package ru.mai.base.pizza.domain

import jakarta.persistence.*
import java.util.*

@Entity
@Table(name = "addresses")
/*
 GenerationType.AUTO - Выбирает стратегию в зависимости от БД, если в бд поддерживаются sequence, то будет использоваться она.
 Иначе - TABLE
 GenerationType.IDENTITY - AUTOINCREMENT
 GenerationType.SEQUENCE - создается seq на уровне БД и используется он
 GenerationType.TABLE - способ генерации, когда ID хранятся в отдельной таблице -> при вставке записи Hibernate делает запрос
 val res = select max(id) from addresses_ids
 id = res + 1
 GenerationType.UUID - генерирует UUID
 */
data class Address(
    @field:Id
    @field:GeneratedValue(
        strategy = GenerationType.UUID
    )
    var id: UUID? = null,

    @field:Column(name = "value")
    var value: String
) {

}