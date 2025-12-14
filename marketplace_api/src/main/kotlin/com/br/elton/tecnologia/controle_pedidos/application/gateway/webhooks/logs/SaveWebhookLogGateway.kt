package com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.logs

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.WebhookLogs

fun interface SaveWebhookLogGateway {

    fun execute(webhookLog: WebhookLogs)
}