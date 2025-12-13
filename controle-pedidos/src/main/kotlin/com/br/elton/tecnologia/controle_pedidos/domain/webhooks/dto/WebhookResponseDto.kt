package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto

import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus

data class WebhookResponseDto (
    var storeId: String,
    var event: OrderStatus,
    var callbackUrl: String,
    var message: String? = null
)