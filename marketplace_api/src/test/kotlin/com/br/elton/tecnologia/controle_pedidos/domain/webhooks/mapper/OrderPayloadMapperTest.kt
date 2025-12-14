package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.mapper

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.order.OrderWebhookEvent
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.WebhookPayloadMapper
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.StrategyConstants
import com.br.elton.tecnologia.controle_pedidos.domain.order.mapper.OrderPayloadMapper
import kotlin.test.Test
import kotlin.test.assertEquals

class OrderPayloadMapperTest {

    private val mapper: WebhookPayloadMapper = OrderPayloadMapper()

    @Test
    fun `buildPayload maps OrderWebhookEvent into payload using extra eventOption`() {
        val event = OrderWebhookEvent(
            storeId = "store-123",
            eventKey = StrategyConstants.ORDER_STATUS,
            event = WebhookEventsOptions.ORDER_CREATED,
            orderId = 99L,
            extra = mapOf("eventOption" to WebhookEventsOptions.ORDER_READY.name)
        )

        val payload = mapper.buildPayload(event) as com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookDispatchOrderDto
        assertEquals("order.ready", payload.event)
        assertEquals("99", payload.orderId)
        assertEquals("store-123", payload.storeId)
    }

    @Test
    fun `buildPayload defaults to ORDER_CREATED when extra is missing or invalid`() {
        val noExtra = OrderWebhookEvent("s1", StrategyConstants.ORDER_STATUS, WebhookEventsOptions.ORDER_CREATED, 1L, null)
        val p1 = mapper.buildPayload(noExtra) as com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookDispatchOrderDto
        assertEquals("order.created", p1.event)

        val invalid = OrderWebhookEvent("s1", StrategyConstants.ORDER_STATUS, WebhookEventsOptions.ORDER_CREATED, 1L, mapOf("eventOption" to "INVALID"))
        val p2 = mapper.buildPayload(invalid) as com.br.elton.tecnologia.controle_pedidos.domain.webhooks.dto.WebhookDispatchOrderDto
        assertEquals("order.created", p2.event)
    }
}
