package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.mapper

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import kotlin.test.Test
import kotlin.test.assertEquals

class PayloadOptionsMapperTest {

    @Test
    fun `execute builds correct payload for each option`() {
        val baseOrderId = "123"
        val storeId = "store-x"

        WebhookEventsOptions.values().forEach { option ->
            val dto = PayloadOptionsMapper.execute(option, baseOrderId, storeId)
            val expectedEvent = when(option){
                WebhookEventsOptions.ORDER_CREATED -> "order.created"
                WebhookEventsOptions.ORDER_PAID -> "order.paid"
                WebhookEventsOptions.ORDER_PENDING_BILLING -> "order.pending_billing"
                WebhookEventsOptions.ORDER_BILLED -> "order.billed"
                WebhookEventsOptions.ORDER_READY -> "order.ready"
                WebhookEventsOptions.ORDER_SHIPPED -> "order.shipped"
            }
            assertEquals(expectedEvent, dto.event)
            assertEquals(baseOrderId, dto.orderId)
            assertEquals(storeId, dto.storeId)
            // timestamp is generated now - just ensure not blank
            kotlin.test.assertTrue(dto.timestamp.isNotBlank())
        }
    }
}
