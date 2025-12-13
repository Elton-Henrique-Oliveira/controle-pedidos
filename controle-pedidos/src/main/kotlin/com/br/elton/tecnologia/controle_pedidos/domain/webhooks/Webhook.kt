package com.br.elton.tecnologia.controle_pedidos.domain.webhooks

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import jakarta.persistence.*

@Entity
@Table(name = "webhooks")
data class Webhook(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var event: WebhookEventsOptions,

    @Column(nullable = true)
    var callbackUrl: String? = null,

    @Column(nullable = false)
    var storeId: String
)