package com.br.elton.tecnologia.controle_pedidos.application.usecase.order

import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderResponseDto

fun interface OrderFindUseCase {
    fun execute(id: Long): OrderResponseDto
}