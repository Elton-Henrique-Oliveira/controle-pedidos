package com.br.elton.tecnologia.controle_pedidos.infra.repository.webhooks

import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.UpdateWebhookCallbackUrlGateway
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook
import org.springframework.stereotype.Service

@Service
class UpdateWebhookCallbackUrlGatewayImpl(
    private val webhookRepository: WebhookRepository,
): UpdateWebhookCallbackUrlGateway {

    override fun execute(webhook: Webhook): Webhook {
        return webhookRepository.save(webhook)
    }
}