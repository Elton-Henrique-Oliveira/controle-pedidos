package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto

data class WebhookCreateResponseDto (
    var success: List<WebhookResponseDto>,
    var failed: List<WebhookResponseDto>
)