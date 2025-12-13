package com.br.elton.tecnologia.controle_pedidos.infra.repository.webhooks

import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.CreateWebhookGateway
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook
import org.springframework.stereotype.Service

@Service
class CreateWebhookGatewayImpl(
    private val webhookRepository: WebhookRepository
) : CreateWebhookGateway {

    override fun execute(webhook: Webhook): Webhook {
        return webhookRepository.save(webhook)
    }
}