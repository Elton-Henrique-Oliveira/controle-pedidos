package com.br.elton.tecnologia.controle_pedidos.application.usecase.webhooks.impl

import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.CreateWebhookGateway
import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.FindWebhookByStoreIdAndEventGateway
import com.br.elton.tecnologia.controle_pedidos.application.usecase.webhooks.WebhookCreateUseCase
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookCreateResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookCreatedDto
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.mapper.WebhookMapper
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class WebhookCreateUseCaseImpl(
    private val createWebhookGateway: CreateWebhookGateway,
    private val findWebhookByStoreIdAndEventGateway: FindWebhookByStoreIdAndEventGateway,
) : WebhookCreateUseCase {

    private val log = LoggerFactory.getLogger(javaClass)

    override fun execute(webhookCreatedDto: WebhookCreatedDto): WebhookCreateResponseDto {

        val webhooksToCreate: List<Webhook> = webhookCreatedDto.storeId.flatMap { storeId ->
            webhookCreatedDto.event.map { event ->
                Webhook(event = event, callbackUrl = webhookCreatedDto.callbackUrl, storeId = storeId)
            }
        }

        val webhookCreatedSuccess: MutableList<WebhookResponseDto> = mutableListOf()
        val webhookCreateFailed: MutableList<WebhookResponseDto> = mutableListOf()

        for (webhook in webhooksToCreate) {
            val findWebhook = findWebhookByStoreIdAndEventGateway.execute(webhook.storeId, webhook.event)
            if (findWebhook != null) {
                webhookCreateFailed.add(
                    WebhookMapper.toWebhookResponseDto(
                        webhook,
                        "Webhok já existe para esse storeId=${webhook.storeId}/event=${webhook.event}"
                    )
                )
                continue
            }

            try {
                val saved = createWebhookGateway.execute(webhook)
                webhookCreatedSuccess.add(WebhookMapper.toWebhookResponseDto(saved))
            } catch (ex: Exception) {
                log.warn("Falha ao criar webhook (storeId=${webhook.storeId}, event=${webhook.event}): ${ex.message}", ex)
                webhookCreateFailed.add(WebhookMapper.toWebhookResponseDto(webhook, ex.message))
            }
        }

        return WebhookCreateResponseDto(
            success = webhookCreatedSuccess,
            failed = webhookCreateFailed
        )
    }
}