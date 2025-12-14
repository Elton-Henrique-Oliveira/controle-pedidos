package com.br.elton.tecnologia.controle_pedidos.application.usecase.order

import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.CreateOrderGateway
import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.GenericWebhookDispatcher
import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.impl.OrderCreateUseCaseImpl
import com.br.elton.tecnologia.controle_pedidos.domain.order.Order
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderCreatedDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.WebhookEvent
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.order.OrderWebhookEvent
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNotNull

class OrderCreateUseCaseImplTest {

    private class FakeCreateOrderGateway : CreateOrderGateway {
        var lastOrder: Order? = null
        override fun execute(order: Order): Order {
            lastOrder = order
            return order.copy(id = 100L)
        }
    }

    private class CapturingDispatcher : GenericWebhookDispatcher {
        var lastEvent: WebhookEvent? = null
        override fun execute(event: WebhookEvent) { lastEvent = event }
    }

    @Test
    fun `execute creates order, maps response, and dispatches webhook`() {
        val createGateway = FakeCreateOrderGateway()
        val dispatcher = CapturingDispatcher()
        val usecase = OrderCreateUseCaseImpl(createGateway, dispatcher)

        val response = usecase.execute(OrderCreatedDto(storeId = "store-abc"))

        assertEquals(100L, response.id)
        assertEquals("store-abc", response.storeId)
        assertEquals(OrderStatus.CREATED, response.status)
        assertEquals(Marketplace.MERCADO_LIVRE, response.marketplace)

        val dispatched = dispatcher.lastEvent
        assertNotNull(dispatched)
        assertIs<OrderWebhookEvent>(dispatched)
        val event = dispatched as OrderWebhookEvent
        assertEquals("store-abc", event.storeId)
        assertEquals(100L, event.orderId)
    }
}
