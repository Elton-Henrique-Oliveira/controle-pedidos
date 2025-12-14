package com.br.elton.tecnologia.controle_webhooks.domain.order

import com.br.elton.tecnologia.controle_webhooks.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_webhooks.domain.order.enums.OrderStatus
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.PrePersist
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "receiver_order")
data class ReceiverOrder(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var orderId: Long,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: OrderStatus,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var marketplace: Marketplace,

    @Column(nullable = false)
    var storeId: String,
) {
    @PrePersist
    fun onCreate() {
        createdAt = LocalDateTime.now()
    }
}
