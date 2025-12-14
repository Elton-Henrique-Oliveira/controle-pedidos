package com.br.elton.tecnologia.controle_pedidos.application.usecase.order

import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus

fun interface OrderUpdateUseCase {

    fun execute(id: Long, status: OrderStatus): OrderResponseDto
}