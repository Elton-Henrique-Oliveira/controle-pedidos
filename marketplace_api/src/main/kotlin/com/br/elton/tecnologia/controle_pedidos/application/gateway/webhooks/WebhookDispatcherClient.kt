package com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions

fun interface WebhookDispatcherClient {

    fun execute(orderId: Long, storeId: String, eventOption: WebhookEventsOptions)
}