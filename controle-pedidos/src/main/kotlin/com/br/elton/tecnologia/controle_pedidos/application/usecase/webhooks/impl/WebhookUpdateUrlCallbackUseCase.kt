package com.br.elton.tecnologia.controle_pedidos.application.usecase.webhooks.impl

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions

fun interface WebhookUpdateUrlCallbackUseCase {

    fun execute(storeId: String, event: WebhookEventsOptions, url: String): WebhookResponseDto
}