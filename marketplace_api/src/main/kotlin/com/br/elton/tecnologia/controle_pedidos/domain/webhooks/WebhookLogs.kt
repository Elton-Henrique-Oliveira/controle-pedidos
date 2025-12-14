package com.br.elton.tecnologia.controle_pedidos.domain.webhooks

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookLogsStatus
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.WebhookEvent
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
@Table(name = "webhooks_logs")
data class WebhookLogs (

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var storeId: String,

    @Column(nullable = false)
    var orderId: String,

    @Column(nullable = true)
    var message: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var event: WebhookEventsOptions,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: WebhookLogsStatus,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime? = null
) {
    @PrePersist
    fun onCreate() {
        createdAt = LocalDateTime.now()
    }
}
