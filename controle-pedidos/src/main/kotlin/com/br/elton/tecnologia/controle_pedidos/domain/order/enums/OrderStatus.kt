package com.br.elton.tecnologia.controle_pedidos.domain.order.enums

// todo(adicionar mais status aqui)
enum class OrderStatus {
    CREATED,
    PAID,
    PENDING_BILLING,
    BILLED,
    READY,
    SHIPPED,
}