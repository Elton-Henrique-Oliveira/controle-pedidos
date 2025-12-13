package com.br.elton.tecnologia.controle_pedidos.application.gateway.order

import com.br.elton.tecnologia.controle_pedidos.domain.order.Order

fun interface FindOrderByIdGateway {

    fun execute(id: Long): Order?
}