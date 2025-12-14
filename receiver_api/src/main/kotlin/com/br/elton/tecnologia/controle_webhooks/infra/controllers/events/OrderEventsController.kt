package com.br.elton.tecnologia.controle_webhooks.infra.controllers.events

import com.br.elton.tecnologia.controle_webhooks.application.usecase.order.ProcesserReceiverOrderWebhookUseCase
import com.br.elton.tecnologia.controle_webhooks.infra.client.order.dto.OrderWebhookEventResponse
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/events")
class OrderEventsController(
    private val processerReceiverOrderWebhookUseCase: ProcesserReceiverOrderWebhookUseCase
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createWebhook(
        @RequestBody orderResponse : OrderWebhookEventResponse
    ) {
        processerReceiverOrderWebhookUseCase.execute(orderWebhookResponse = orderResponse)
    }
}