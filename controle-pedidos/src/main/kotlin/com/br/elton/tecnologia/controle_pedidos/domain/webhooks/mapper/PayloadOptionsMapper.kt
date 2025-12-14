package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.mapper

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookDispatchOrderDto
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import java.time.LocalDateTime

object PayloadOptionsMapper {

    fun execute(
        eventOption: WebhookEventsOptions,
        orderId: String,
        storeId: String
    ): WebhookDispatchOrderDto {
        val eventValue = when (eventOption) {
            WebhookEventsOptions.ORDER_CREATED -> "order.created"
            WebhookEventsOptions.ORDER_PAID -> "order.paid"
            WebhookEventsOptions.ORDER_PENDING_BILLING -> "order.pending_billing"
            WebhookEventsOptions.ORDER_BILLED -> "order.billed"
            WebhookEventsOptions.ORDER_READY -> "order.ready"
            WebhookEventsOptions.ORDER_SHIPPED -> "order.shipped"
        }

        val timestamp = LocalDateTime.now().toString()

        return WebhookDispatchOrderDto(
            event = eventValue,
            orderId = orderId,
            storeId = storeId,
            timestamp = timestamp
        )
    }
}