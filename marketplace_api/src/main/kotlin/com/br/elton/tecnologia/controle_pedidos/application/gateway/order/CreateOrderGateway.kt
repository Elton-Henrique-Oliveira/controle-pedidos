package com.br.elton.tecnologia.controle_pedidos.application.gateway.order

import com.br.elton.tecnologia.controle_pedidos.domain.order.Order

interface CreateOrderGateway {

    fun execute(order: Order) : Order
}