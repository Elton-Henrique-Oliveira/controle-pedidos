package com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.order

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.WebhookEvent

data class OrderWebhookEvent(
    override val storeId: String,
    override val eventKey: String,
    override val event: WebhookEventsOptions,
    val orderId: Long,
    val extra: Map<String, Any>? = null
) : WebhookEvent