package com.br.elton.tecnologia.controle_pedidos.application.usecase.order

import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus

fun interface ListStatusByMarketplaceUseCase {

    fun execute(marketplace: Marketplace): List<OrderStatus>
}