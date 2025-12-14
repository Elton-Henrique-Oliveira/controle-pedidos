package com.br.elton.tecnologia.controle_pedidos.domain.order.mapper

import com.br.elton.tecnologia.controle_pedidos.domain.order.Order
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import kotlin.test.Test
import kotlin.test.assertEquals

class OrderMapperTest {

    @Test
    fun `toOrderResponseDto maps correctly`() {
        val order = Order(
            id = 10L,
            status = OrderStatus.PAID,
            marketplace = Marketplace.MERCADO_LIVRE,
            storeId = "store-1"
        )

        val dto = OrderMapper.toOrderResponseDto(order)

        assertEquals(10L, dto.id)
        assertEquals("store-1", dto.storeId)
        assertEquals(OrderStatus.PAID, dto.status)
        assertEquals(Marketplace.MERCADO_LIVRE, dto.marketplace)
    }
}
