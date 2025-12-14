package com.br.elton.tecnologia.controle_webhooks.infra.repository.order.impl

import com.br.elton.tecnologia.controle_webhooks.application.gateway.order.SaveReceiverWebhooksGateway
import com.br.elton.tecnologia.controle_webhooks.domain.order.ReceiverWebhooks
import com.br.elton.tecnologia.controle_webhooks.infra.repository.order.ReceiverWebhooksRepository
import org.springframework.stereotype.Service

@Service
class SaveReceiverWebhooksGatewayImpl(
    private val receiverWebhooksRepository: ReceiverWebhooksRepository
) : SaveReceiverWebhooksGateway{

    override fun execute(receiverWebhooks: ReceiverWebhooks) {
        receiverWebhooksRepository.save(receiverWebhooks)
    }
}