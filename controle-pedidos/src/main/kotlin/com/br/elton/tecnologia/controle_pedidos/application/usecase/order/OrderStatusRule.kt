package com.br.elton.tecnologia.controle_pedidos.application.usecase.order

import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus

interface OrderStatusRule {
    fun validate(current: OrderStatus, next: OrderStatus)
}