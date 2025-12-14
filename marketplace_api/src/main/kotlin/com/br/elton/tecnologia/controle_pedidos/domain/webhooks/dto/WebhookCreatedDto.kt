package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions

data class WebhookCreatedDto (
    var storeId: List<String>,
    var event: List<WebhookEventsOptions>,
    var callbackUrl: String,
)