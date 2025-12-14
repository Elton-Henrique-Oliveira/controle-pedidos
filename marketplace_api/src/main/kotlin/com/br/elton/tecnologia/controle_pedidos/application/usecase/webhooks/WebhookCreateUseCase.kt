package com.br.elton.tecnologia.controle_pedidos.application.usecase.webhooks

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookCreateResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookCreatedDto

fun interface WebhookCreateUseCase {

    fun execute(webhookCreatedDto: WebhookCreatedDto): WebhookCreateResponseDto
}