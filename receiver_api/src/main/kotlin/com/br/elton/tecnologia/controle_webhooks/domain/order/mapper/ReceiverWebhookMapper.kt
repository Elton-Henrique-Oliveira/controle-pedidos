package com.br.elton.tecnologia.controle_webhooks.domain.order.mapper

import com.br.elton.tecnologia.controle_webhooks.domain.order.ReceiverWebhooks
import com.br.elton.tecnologia.controle_webhooks.infra.client.order.dto.OrderWebhookEventResponse

object ReceiverWebhookMapper {

    fun toReceiverWebhook(
        orderWebhookResponse: OrderWebhookEventResponse,
        message: String? = null,
    ): ReceiverWebhooks {
        return ReceiverWebhooks(
            orderId = orderWebhookResponse.orderId,
            storeId = orderWebhookResponse.storeId,
            event = orderWebhookResponse.event,
            timestamp = orderWebhookResponse.timestamp,
            message = message,
        )
    }
}