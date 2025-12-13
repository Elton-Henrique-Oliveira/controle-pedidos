package com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook

fun interface CreateWebhookGateway {

    fun execute(webhook: Webhook): Webhook
}