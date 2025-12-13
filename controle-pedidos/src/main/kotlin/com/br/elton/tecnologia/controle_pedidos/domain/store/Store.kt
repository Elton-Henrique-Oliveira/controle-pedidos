package com.br.elton.tecnologia.controle_pedidos.domain.store

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "stores")
data class Store(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var name: String,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime? = null
) {

    @PrePersist
    fun onCreate() {
        createdAt = LocalDateTime.now()
    }
}
