package com.br.elton.tecnologia.controle_pedidos.domain.order.mapper

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.mapper.PayloadOptionsMapper
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.StrategyConstants
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.WebhookEvent
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.WebhookPayloadMapper
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.order.OrderWebhookEvent
import org.springframework.stereotype.Component

@Component(StrategyConstants.ORDER_STATUS)
class OrderPayloadMapper : WebhookPayloadMapper {

    override val key: String = StrategyConstants.ORDER_STATUS

    override fun buildPayload(event: WebhookEvent): Any {
        val orderEvent = event as? OrderWebhookEvent
            ?: throw IllegalArgumentException("Event is not OrderWebhookEvent for key=$key")

        val eventOptionStr = orderEvent.extra?.get("eventOption") as? String
        val eventOption = try {
            if (eventOptionStr != null) WebhookEventsOptions.valueOf(eventOptionStr) else WebhookEventsOptions.ORDER_CREATED
        } catch (_: Exception) {
            WebhookEventsOptions.ORDER_CREATED
        }

        return PayloadOptionsMapper.execute(
            eventOption = eventOption,
            orderId = orderEvent.orderId.toString(),
            storeId = orderEvent.storeId
        )
    }
}