package com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook

fun interface UpdateWebhookCallbackUrlGateway {

    fun execute(webhook: Webhook): Webhook
}