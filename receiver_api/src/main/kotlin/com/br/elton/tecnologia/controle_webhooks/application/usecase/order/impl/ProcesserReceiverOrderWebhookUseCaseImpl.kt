package com.br.elton.tecnologia.controle_webhooks.application.usecase.order.impl

import com.br.elton.tecnologia.controle_webhooks.application.gateway.order.FindOrderByIdGateway
import com.br.elton.tecnologia.controle_webhooks.application.gateway.order.SaveReceiverOrderGateway
import com.br.elton.tecnologia.controle_webhooks.application.gateway.order.SaveReceiverWebhooksGateway
import com.br.elton.tecnologia.controle_webhooks.application.usecase.order.ProcesserReceiverOrderWebhookUseCase
import com.br.elton.tecnologia.controle_webhooks.domain.order.mapper.ReceiverOrderMapper
import com.br.elton.tecnologia.controle_webhooks.domain.order.mapper.ReceiverWebhookMapper
import com.br.elton.tecnologia.controle_webhooks.infra.client.order.dto.OrderWebhookEventResponse
import org.springframework.stereotype.Service

@Service
class ProcesserReceiverOrderWebhookUseCaseImpl(
    private val findOrderByIdGateway: FindOrderByIdGateway,
    private val saveReceiverOrderGateway: SaveReceiverOrderGateway,
    private val saveReceiverWebhooksGateway: SaveReceiverWebhooksGateway
) : ProcesserReceiverOrderWebhookUseCase {

    override fun execute(orderWebhookResponse: OrderWebhookEventResponse) {
        val order = findOrderByIdGateway.execute(orderWebhookResponse.orderId)

        val message = if (order == null) {
            "Order not found in Orders api"
        } else {
            saveReceiverOrderGateway.execute(ReceiverOrderMapper.toReceiverOrder(order))
            null
        }

        saveReceiverWebhooksGateway.execute(
            receiverWebhooks =
                ReceiverWebhookMapper
                    .toReceiverWebhook(orderWebhookResponse, message)
        )
    }
}