package com.br.elton.tecnologia.controle_webhooks.application.gateway.order

import com.br.elton.tecnologia.controle_webhooks.domain.order.ReceiverWebhooks

fun interface SaveReceiverWebhooksGateway {

    fun execute(receiverWebhooks: ReceiverWebhooks)
}