package com.br.elton.tecnologia.controle_webhooks.application.usecase.order

import com.br.elton.tecnologia.controle_webhooks.infra.client.order.dto.OrderWebhookEventResponse

fun interface ProcesserReceiverOrderWebhookUseCase {

    fun execute(orderWebhookResponse: OrderWebhookEventResponse)
}