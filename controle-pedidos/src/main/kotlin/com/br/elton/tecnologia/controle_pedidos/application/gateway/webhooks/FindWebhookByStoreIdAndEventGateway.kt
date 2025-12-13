package com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions

fun interface FindWebhookByStoreIdAndEventGateway {

    fun execute(storeId: String, event: WebhookEventsOptions): Webhook?
}