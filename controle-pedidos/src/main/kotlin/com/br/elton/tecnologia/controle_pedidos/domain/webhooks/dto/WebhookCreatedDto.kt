package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto

import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus

data class WebhookCreatedDto (
    var storeId: List<String>,
    var event: List<OrderStatus>,
    var callbackUrl: String,
)