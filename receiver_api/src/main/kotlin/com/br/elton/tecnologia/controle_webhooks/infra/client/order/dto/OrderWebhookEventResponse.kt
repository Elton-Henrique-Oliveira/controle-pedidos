package com.br.elton.tecnologia.controle_webhooks.infra.client.order.dto

import com.fasterxml.jackson.annotation.JsonIgnoreProperties

@JsonIgnoreProperties(ignoreUnknown = true)
data class OrderWebhookEventResponse (
    val event: String,
    val orderId: String,
    val storeId: String,
    val timestamp: String,
)