package com.br.elton.tecnologia.controle_pedidos.application.usecase.order

import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.rules.MercadoLivreOrderStatusRule
import org.junit.jupiter.api.Test
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class OrderStatusRuleResolverTest {

    @Test
    fun `resolve returns the rule that supports the marketplace`() {
        val resolver = OrderStatusRuleResolver(listOf(MercadoLivreOrderStatusRule()))
        val rule = resolver.resolve(Marketplace.MERCADO_LIVRE)
        assertNotNull(rule)
        assertTrue(rule.supports(Marketplace.MERCADO_LIVRE))
    }
}
