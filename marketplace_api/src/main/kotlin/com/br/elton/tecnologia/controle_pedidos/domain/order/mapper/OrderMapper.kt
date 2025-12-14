package com.br.elton.tecnologia.controle_pedidos.domain.order.mapper

import com.br.elton.tecnologia.controle_pedidos.domain.order.Order
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderResponseDto

object OrderMapper {

    fun toOrderResponseDto(order: Order) : OrderResponseDto {
        return OrderResponseDto(
            id = order.id!!,
            storeId = order.storeId,
            status = order.status,
            marketplace = order.marketplace,
        )
    }
}