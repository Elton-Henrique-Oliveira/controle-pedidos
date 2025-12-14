package com.br.elton.tecnologia.controle_pedidos.application.usecase.order

import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderCreatedDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderResponseDto

fun interface OrderCreateUseCase {

    fun execute(orderCreatedDto: OrderCreatedDto) : OrderResponseDto
}