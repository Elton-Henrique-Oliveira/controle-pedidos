package com.br.elton.tecnologia.controle_pedidos.application.usecase.webhooks.logs

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookLogsStatus

fun interface SaveWebhookLogUseCase {

    fun execute(storeId: String, orderId: String, event: WebhookEventsOptions, status: WebhookLogsStatus, errorMessage: String)
}