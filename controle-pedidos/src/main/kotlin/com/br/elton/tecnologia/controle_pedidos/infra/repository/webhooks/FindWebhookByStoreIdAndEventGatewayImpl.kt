package com.br.elton.tecnologia.controle_pedidos.infra.repository.webhooks

import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.FindWebhookByStoreIdAndEventGateway
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook
import org.springframework.stereotype.Service

@Service
class FindWebhookByStoreIdAndEventGatewayImpl(
    private val webhookRepository: WebhookRepository
): FindWebhookByStoreIdAndEventGateway  {

    override fun execute(storeId: String, event: OrderStatus): Webhook? {
        return webhookRepository.findByStoreIdAndEvent(storeId, event)
    }
}