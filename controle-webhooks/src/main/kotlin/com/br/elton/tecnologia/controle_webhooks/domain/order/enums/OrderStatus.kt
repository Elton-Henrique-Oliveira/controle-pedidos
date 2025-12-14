package com.br.elton.tecnologia.controle_webhooks.domain.order.enums

enum class OrderStatus {
    CREATED,
    PAID,
    PENDING_BILLING,
    BILLED,
    READY,
    SHIPPED,
}