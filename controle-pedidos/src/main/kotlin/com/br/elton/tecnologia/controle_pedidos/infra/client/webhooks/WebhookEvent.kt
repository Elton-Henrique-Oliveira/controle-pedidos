package com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions

interface WebhookEvent {
    val storeId: String
    val event: WebhookEventsOptions
    val eventKey: String
}