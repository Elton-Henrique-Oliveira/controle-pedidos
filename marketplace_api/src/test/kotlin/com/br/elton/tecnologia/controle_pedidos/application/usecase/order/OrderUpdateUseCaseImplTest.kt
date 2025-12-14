package com.br.elton.tecnologia.controle_pedidos.application.usecase.order

import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.FindOrderByIdGateway
import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.UpdateOrderGateway
import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.GenericWebhookDispatcher
import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.impl.OrderUpdateUseCaseImpl
import com.br.elton.tecnologia.controle_pedidos.domain.order.Order
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import com.br.elton.tecnologia.controle_pedidos.domain.order.exeption.InvalidOrderStatusTransition
import com.br.elton.tecnologia.controle_pedidos.domain.order.exeption.OrderNotFound
import com.br.elton.tecnologia.controle_pedidos.domain.order.rules.MercadoLivreOrderStatusRule
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.WebhookEvent
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.order.OrderWebhookEvent
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertFailsWith

class OrderUpdateUseCaseImplTest {

    private class FakeFindOrderByIdGateway(private val order: Order?) : FindOrderByIdGateway {
        override fun execute(id: Long): Order? = order
    }

    private class CapturingUpdateOrderGateway : UpdateOrderGateway {
        var lastOrder: Order? = null
        override fun execute(order: Order): Order {
            lastOrder = order
            return order
        }
    }

    private class CapturingDispatcher : GenericWebhookDispatcher {
        var lastEvent: WebhookEvent? = null
        override fun execute(event: WebhookEvent) { lastEvent = event }
    }

    @Test
    fun `execute updates order and dispatches webhook for valid transition`() {
        val existing = Order(id = 5L, status = OrderStatus.CREATED, marketplace = Marketplace.MERCADO_LIVRE, storeId = "store-1")
        val findGateway = FakeFindOrderByIdGateway(existing)
        val updateGateway = CapturingUpdateOrderGateway()
        val dispatcher = CapturingDispatcher()
        val resolver = OrderStatusRuleResolver(listOf(MercadoLivreOrderStatusRule()))

        val usecase = OrderUpdateUseCaseImpl(findGateway, updateGateway, dispatcher, resolver)

        val response: OrderResponseDto = usecase.execute(5L, OrderStatus.PAID)

        assertEquals(OrderStatus.PAID, response.status)
        assertEquals(5L, response.id)

        val dispatched = dispatcher.lastEvent
        assertNotNull(dispatched)
        assertIs<OrderWebhookEvent>(dispatched)
        val event = dispatched as OrderWebhookEvent
        assertEquals("store-1", event.storeId)
        assertEquals(5L, event.orderId)
    }

    @Test
    fun `execute throws when order not found`() {
        val findGateway = FakeFindOrderByIdGateway(null)
        val updateGateway = CapturingUpdateOrderGateway()
        val dispatcher = CapturingDispatcher()
        val resolver = OrderStatusRuleResolver(listOf(MercadoLivreOrderStatusRule()))
        val usecase = OrderUpdateUseCaseImpl(findGateway, updateGateway, dispatcher, resolver)

        assertFailsWith<OrderNotFound> { usecase.execute(999L, OrderStatus.PAID) }
    }

    @Test
    fun `execute throws when invalid transition`() {
        val existing = Order(id = 10L, status = OrderStatus.CREATED, marketplace = Marketplace.MERCADO_LIVRE, storeId = "s1")
        val findGateway = FakeFindOrderByIdGateway(existing)
        val updateGateway = CapturingUpdateOrderGateway()
        val dispatcher = CapturingDispatcher()
        val resolver = OrderStatusRuleResolver(listOf(MercadoLivreOrderStatusRule()))
        val usecase = OrderUpdateUseCaseImpl(findGateway, updateGateway, dispatcher, resolver)

        assertFailsWith<InvalidOrderStatusTransition> { usecase.execute(10L, OrderStatus.SHIPPED) }
    }
}
