package com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks

import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.WebhookEvent

fun interface GenericWebhookDispatcher {
    fun execute(event: WebhookEvent)
}

