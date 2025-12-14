package com.br.elton.tecnologia.controle_pedidos.application.usecase.webhooks.logs.impl

import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.logs.SaveWebhookLogGateway
import com.br.elton.tecnologia.controle_pedidos.application.usecase.webhooks.logs.SaveWebhookLogUseCase
import com.br.elton.tecnologia.controle_pedidos.domain.order.mapper.OrderPayloadMapper
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.WebhookLogs
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookLogsStatus
import org.springframework.stereotype.Service

@Service
class SaveWebhookLogUseCaseImpl(
    private val saveWebhookLogGateway: SaveWebhookLogGateway
) : SaveWebhookLogUseCase {

    override fun execute(storeId: String, orderId: String, event: WebhookEventsOptions, status: WebhookLogsStatus, errorMessage: String) {
        saveWebhookLogGateway.execute(
            WebhookLogs(
                storeId = storeId,
                orderId = orderId,
                event = event,
                status = status,
                message = errorMessage,
            )
        )
    }
}