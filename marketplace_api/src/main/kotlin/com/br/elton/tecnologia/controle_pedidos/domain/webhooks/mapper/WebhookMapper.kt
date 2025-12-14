package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.mapper

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookResponseDto

object WebhookMapper {

    fun toWebhookResponseDto(webhook: Webhook, message: String? = null) : WebhookResponseDto {
        return WebhookResponseDto(
            storeId = webhook.storeId,
            event = webhook.event,
            callbackUrl = webhook.callbackUrl,
            message = message,
        )
    }
}