package ru.mai.base.pizza.domain

import jakarta.persistence.*
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import java.time.LocalDate

@Entity
@Table(name = "users", schema = "public")
data class User(
    @field:Id
    @field:SequenceGenerator(name="users_ids_seq_gen", sequenceName = "users_id_seq", allocationSize = 1)
    @field:GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "users_ids_seq_gen")
    @field:Column(name = "id", nullable = false)
    var id: Long? = null,

    @field:Column(name = "full_name", nullable = false, length = 400)
    var fullName: String? = null,

    @field:Column(name = "birth_date", nullable = false)
    var birthDate: LocalDate? = null,

    @field:Column(name = "phone", nullable = false, length = 11)
    var phone: String? = null,

    @field:JdbcTypeCode(SqlTypes.JSON)
    @field:Column(name = "social_network_links")
    var socialNetworkLinks: Map<String, Any>? = null,

    @field:Column(name = "password", nullable = false, length = 128)
    var password: String? = null,

    @field:Column(name = "email", nullable = false, length = 128)
    var email: String? = null,
) {

}