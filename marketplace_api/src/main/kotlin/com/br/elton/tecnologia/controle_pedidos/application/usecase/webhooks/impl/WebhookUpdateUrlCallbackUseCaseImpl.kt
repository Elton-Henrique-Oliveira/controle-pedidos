package com.br.elton.tecnologia.controle_pedidos.application.usecase.webhooks.impl

import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.FindWebhookByStoreIdAndEventGateway
import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.UpdateWebhookCallbackUrlGateway
import com.br.elton.tecnologia.controle_pedidos.application.usecase.webhooks.WebhookUpdateUrlCallbackUseCase
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.exeption.WebhookNotFoundByStoreIdAndEvent
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.mapper.WebhookMapper
import org.springframework.stereotype.Service

@Service
class WebhookUpdateUrlCallbackUseCaseImpl(
    private val updateWebhookCallbackUrlGateway: UpdateWebhookCallbackUrlGateway,
    private val findWebhookByStoreIdAndEventGateway: FindWebhookByStoreIdAndEventGateway,
) : WebhookUpdateUrlCallbackUseCase {

    override fun execute(
        storeId: String,
        event: WebhookEventsOptions,
        url: String
    ): WebhookResponseDto {
        val webhook =
            findWebhookByStoreIdAndEventGateway.execute(storeId, event)
                ?: throw WebhookNotFoundByStoreIdAndEvent(storeId, event.name)

        val webhookUpdated = updateWebhookCallbackUrlGateway.execute(
            webhook.copy(callbackUrl = url)
        )

        return WebhookMapper.toWebhookResponseDto(webhookUpdated)
    }
}