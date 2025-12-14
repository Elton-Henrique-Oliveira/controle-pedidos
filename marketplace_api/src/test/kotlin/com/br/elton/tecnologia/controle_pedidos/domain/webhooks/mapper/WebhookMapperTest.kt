package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.mapper

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class WebhookMapperTest {

    @Test
    fun `toWebhookResponseDto maps fields and message`() {
        val webhook = Webhook(
            id = 1L,
            event = WebhookEventsOptions.ORDER_CREATED,
            callbackUrl = "https://cb",
            storeId = "store-9"
        )

        val dto1 = WebhookMapper.toWebhookResponseDto(webhook)
        assertEquals("store-9", dto1.storeId)
        assertEquals(WebhookEventsOptions.ORDER_CREATED, dto1.event)
        assertEquals("https://cb", dto1.callbackUrl)
        assertNull(dto1.message)

        val dto2 = WebhookMapper.toWebhookResponseDto(webhook, message = "ok")
        assertEquals("ok", dto2.message)
    }
}
