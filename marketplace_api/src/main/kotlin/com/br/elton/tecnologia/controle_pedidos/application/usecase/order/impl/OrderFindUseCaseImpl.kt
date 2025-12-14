package com.br.elton.tecnologia.controle_pedidos.application.usecase.order.impl

import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.FindOrderByIdGateway
import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.OrderFindUseCase
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.exeption.OrderNotFound
import com.br.elton.tecnologia.controle_pedidos.domain.order.mapper.OrderMapper
import org.springframework.stereotype.Service

@Service
class OrderFindUseCaseImpl(
    private val findOrderByIdGateway: FindOrderByIdGateway,
): OrderFindUseCase {

    override fun execute(id: Long): OrderResponseDto {

        val order = findOrderByIdGateway.execute(id) ?: throw OrderNotFound(id.toString())

        val orderResponse =  OrderMapper.toOrderResponseDto(
            order
        )

        return orderResponse
    }
}