package com.br.elton.tecnologia.controle_pedidos.application.usecase.order.impl

import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.CreateOrderGateway
import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.OrderCreateUseCase
import com.br.elton.tecnologia.controle_pedidos.domain.order.Order
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderCreatedDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import com.br.elton.tecnologia.controle_pedidos.domain.order.mapper.OrderMapper
import org.springframework.stereotype.Service

@Service
class OrderCreateUseCaseImpl(
    private val createOrderGateway: CreateOrderGateway
): OrderCreateUseCase {
    override fun execute(orderCreatedDto: OrderCreatedDto): OrderResponseDto {

        val order = Order(
            storeId = orderCreatedDto.storeId,
            status = OrderStatus.CREATED
        )

        return OrderMapper.toOrderResponseDto(
            order = createOrderGateway.execute(order)
        )
    }
}