package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.mapper

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookDispatchOrderDto
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import java.time.LocalDateTime

object PayloadOptionsMapper {

    fun execute(
        eventOption: WebhookEventsOptions,
        orderId: String = "order_123",
        storeId: String = "store_001"
    ): WebhookDispatchOrderDto {
        val eventValue = when (eventOption) {
            WebhookEventsOptions.ORDER_CREATED -> "order.created"
            WebhookEventsOptions.ORDER_PAID -> "order.paid"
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