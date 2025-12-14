package com.br.elton.tecnologia.controle_pedidos.domain.order.rules

import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus

interface OrderStatusRule {
    fun supports(marketplace: Marketplace): Boolean

    fun validate(current: OrderStatus, next: OrderStatus)
}