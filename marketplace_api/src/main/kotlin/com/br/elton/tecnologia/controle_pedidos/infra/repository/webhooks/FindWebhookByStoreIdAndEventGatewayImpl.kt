package com.br.elton.tecnologia.controle_pedidos.infra.repository.webhooks

import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.FindWebhookByStoreIdAndEventGateway
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import org.springframework.stereotype.Service

@Service
class FindWebhookByStoreIdAndEventGatewayImpl(
    private val webhookRepository: WebhookRepository
): FindWebhookByStoreIdAndEventGateway  {

    override fun execute(storeId: String, event: WebhookEventsOptions): Webhook? {
        return webhookRepository.findByStoreIdAndEvent(storeId, event)
    }
}