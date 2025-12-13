package com.br.elton.tecnologia.controle_pedidos.infra.controllers.webhooks

import com.br.elton.tecnologia.controle_pedidos.application.usecase.webhooks.WebhookCreateUseCase
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookCreateResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookCreatedDto
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.servlet.support.ServletUriComponentsBuilder

@RestController
@RequestMapping("/webhooks")
class WebhookController(
    private val webhookCreateUseCase: WebhookCreateUseCase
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
}