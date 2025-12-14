package com.br.elton.tecnologia.controle_pedidos.domain.order.enums

enum class OrderStatus {
    CREATED,
    PAID,
    PENDING_BILLING,
    BILLED,
    READY,
    SHIPPED,
}