package com.br.elton.tecnologia.controle_pedidos.domain.order

import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "orders")
data class Order(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: OrderStatus,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var marketplace: Marketplace,

    @Column(nullable = false)
    var storeId: String
) {

    @PrePersist
    fun onCreate() {
        createdAt = LocalDateTime.now()
    }
}
