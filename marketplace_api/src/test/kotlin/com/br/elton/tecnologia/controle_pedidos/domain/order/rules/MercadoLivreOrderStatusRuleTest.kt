package com.br.elton.tecnologia.controle_pedidos.domain.order.rules

import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import com.br.elton.tecnologia.controle_pedidos.domain.order.exeption.InvalidOrderStatusTransition
import com.br.elton.tecnologia.controle_pedidos.domain.order.rules.MercadoLivreOrderStatusRule
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class MercadoLivreOrderStatusRuleTest {

    private val rule = MercadoLivreOrderStatusRule()

    @Test
    fun `supports only Mercado Livre`() {
        assertTrue(rule.supports(Marketplace.MERCADO_LIVRE))
    }

    @Test
    fun `validate allows configured transitions and rejects invalid ones`() {
        // valid transitions chain
        rule.validate(OrderStatus.CREATED, OrderStatus.PAID)
        rule.validate(OrderStatus.PAID, OrderStatus.PENDING_BILLING)
        rule.validate(OrderStatus.PENDING_BILLING, OrderStatus.BILLED)
        rule.validate(OrderStatus.BILLED, OrderStatus.READY)
        rule.validate(OrderStatus.READY, OrderStatus.SHIPPED)

        // invalid example: CREATED -> SHIPPED
        assertFailsWith<InvalidOrderStatusTransition> {
            rule.validate(OrderStatus.CREATED, OrderStatus.SHIPPED)
        }

        // same status is allowed (no-op)
        rule.validate(OrderStatus.PAID, OrderStatus.PAID)
    }

    @Test
    fun `orderedStatuses returns full chain in expected order`() {
        val list = rule.orderedStatuses()
        assertEquals(
            listOf(
                OrderStatus.CREATED,
                OrderStatus.PAID,
                OrderStatus.PENDING_BILLING,
                OrderStatus.BILLED,
                OrderStatus.READY,
                OrderStatus.SHIPPED
            ),
            list
        )
    }
}
