package ru.mai.base.pizza.demo

import jakarta.persistence.*

@Entity
data class Author(
    @field:Id @field:GeneratedValue(strategy = GenerationType.IDENTITY) @field:Column(
        name = "id",
        nullable = false,
    ) var id: Long? = null,
    @field:Column @field:OneToMany(
        fetch = FetchType.LAZY,
        mappedBy = "author",
    ) var books: MutableList<Book> = mutableListOf(),
) {
    override fun toString(): String = "Author(id=$id, books=$books)"
}

@Entity
data class Book(
    @field:Id @field:GeneratedValue(strategy = GenerationType.IDENTITY) @field:Column(
        name = "id",
        nullable = false,
    ) var id: Long? = null,
    @field:Column var title: String? = null,
    @ManyToOne(fetch = FetchType.EAGER) var author: Author? = null,
)
