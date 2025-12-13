package com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks

interface WebhookDispatchStrategy {
    val key: String
    fun buildPayload(event: WebhookEvent): Any
    fun headers(event: WebhookEvent): Map<String, String> = emptyMap()
}

typealias WebhookPayloadMapper = WebhookDispatchStrategy
