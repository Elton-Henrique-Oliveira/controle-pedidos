package com.br.elton.tecnologia.controle_webhooks.domain.order

import com.br.elton.tecnologia.controle_webhooks.domain.order.dto.OrderResponseDto
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.PrePersist
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "receiver_webhooks")
data class ReceiverWebhooks(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    val event: String,

    @Column(nullable = false)
    val orderId: String,

    @Column(nullable = false)
    val storeId: String,

    @Column(nullable = false)
    val timestamp: String,

    @Column(nullable = true)
    val message: String? = null,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime? = null
) {
    @PrePersist
    fun onCreate() {
        createdAt = LocalDateTime.now()
    }
}
