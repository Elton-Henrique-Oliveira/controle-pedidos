package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums

enum class WebhookEventsOptions {
    ORDER_CREATED,
    ORDER_PAID,
    ORDER_PENDING_BILLING,
    ORDER_BILLED,
    ORDER_READY,
    ORDER_SHIPPED
}