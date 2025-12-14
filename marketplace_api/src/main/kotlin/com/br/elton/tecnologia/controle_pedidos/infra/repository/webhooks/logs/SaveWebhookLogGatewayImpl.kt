package com.br.elton.tecnologia.controle_pedidos.infra.repository.webhooks.logs

import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.logs.SaveWebhookLogGateway
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.WebhookLogs
import org.springframework.stereotype.Service

@Service
class SaveWebhookLogGatewayImpl(
    private val webhookLogsRepository: WebhookLogsRepository,
): SaveWebhookLogGateway {

    override fun execute(webhookLog: WebhookLogs) {
        webhookLogsRepository.save(webhookLog)
    }
}