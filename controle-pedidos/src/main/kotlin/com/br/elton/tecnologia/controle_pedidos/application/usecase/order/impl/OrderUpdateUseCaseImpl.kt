package com.br.elton.tecnologia.controle_pedidos.application.usecase.order.impl

import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.FindOrderByIdGateway
import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.UpdateOrderGateway
import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.OrderUpdateUseCase
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import com.br.elton.tecnologia.controle_pedidos.domain.order.exeption.OrderNotFound
import com.br.elton.tecnologia.controle_pedidos.domain.order.mapper.OrderMapper
import org.springframework.stereotype.Service

@Service
class OrderUpdateUseCaseImpl(
    private val findOrderByIdGateway: FindOrderByIdGateway,
    private val updateOrderGateway: UpdateOrderGateway,
): OrderUpdateUseCase {

    override fun execute(id: Long, status: OrderStatus): OrderResponseDto {

        val order = findOrderByIdGateway.execute(id) ?: throw OrderNotFound(id.toString())

        // todo(criar motor de validação de etapas, terá um fluxo ordenado que a order deve passar)
        return OrderMapper.toOrderResponseDto(
            order = updateOrderGateway.execute(order.copy(status = status))
        )
    }
}