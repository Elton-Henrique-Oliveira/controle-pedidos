package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto

data class WebhookDispatchOrderDto (
    val event: String,
    val orderId: String,
    val storeId: String,
    val timestamp: String
)