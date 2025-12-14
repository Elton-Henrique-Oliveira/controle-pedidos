package com.br.elton.tecnologia.controle_pedidos.application.usecase.order

import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.impl.ListStatusByMarketplaceUseCaseImpl
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import com.br.elton.tecnologia.controle_pedidos.domain.order.rules.MercadoLivreOrderStatusRule
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class ListStatusByMarketplaceUseCaseImplTest {

    @Test
    fun `execute returns ordered statuses from rule`() {
        val resolver = OrderStatusRuleResolver(listOf(MercadoLivreOrderStatusRule()))
        val usecase = ListStatusByMarketplaceUseCaseImpl(resolver)

        val result = usecase.execute(Marketplace.MERCADO_LIVRE)

        assertEquals(
            listOf(
                OrderStatus.CREATED,
                OrderStatus.PAID,
                OrderStatus.PENDING_BILLING,
                OrderStatus.BILLED,
                OrderStatus.READY,
                OrderStatus.SHIPPED
            ),
            result
        )
    }
}
