package com.br.elton.tecnologia.controle_pedidos.infra.controllers.webhooks

import com.br.elton.tecnologia.controle_pedidos.application.usecase.webhooks.WebhookCreateUseCase
import com.br.elton.tecnologia.controle_pedidos.application.usecase.webhooks.impl.WebhookUpdateUrlCallbackUseCase
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookCreateResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookCreatedDto
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.servlet.support.ServletUriComponentsBuilder

@RestController
@RequestMapping("/webhooks")
class WebhookController(
    private val webhookCreateUseCase: WebhookCreateUseCase,
    private val webhookUpdateUrlCallbackUseCase: WebhookUpdateUrlCallbackUseCase,
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createWebhook(
        @RequestBody webhookCreatedDto: WebhookCreatedDto
    ): ResponseEntity<WebhookCreateResponseDto> {
        val result = webhookCreateUseCase.execute(webhookCreatedDto)
        val location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/webhooks")
            .buildAndExpand(result)
            .toUri()
        return ResponseEntity.created(location).body(result)
    }

    @PatchMapping("/{storeId}/{event}")
    @ResponseStatus(HttpStatus.OK)
    fun updateCallbackUrl(
        @PathVariable storeId: String,
        @PathVariable event: WebhookEventsOptions,
        @RequestBody callbackUrl: String
    ): ResponseEntity<WebhookResponseDto>{
        val result = webhookUpdateUrlCallbackUseCase.execute(storeId, event, callbackUrl)
        return ResponseEntity.ok(result)
    }
}