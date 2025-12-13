package com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks

import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook

fun interface FindWebhookByStoreIdAndEventGateway {

    fun execute(storeId: String, event: OrderStatus): Webhook?
}