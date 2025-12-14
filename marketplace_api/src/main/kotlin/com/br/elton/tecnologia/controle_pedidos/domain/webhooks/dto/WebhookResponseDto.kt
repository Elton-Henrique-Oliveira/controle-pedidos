package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions

data class WebhookResponseDto (
    var storeId: String,
    var event: WebhookEventsOptions,
    var callbackUrl: String? = null,
    var message: String? = null
)