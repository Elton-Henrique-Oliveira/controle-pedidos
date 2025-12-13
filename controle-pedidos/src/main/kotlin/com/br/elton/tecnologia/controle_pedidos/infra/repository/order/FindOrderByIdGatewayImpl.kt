package com.br.elton.tecnologia.controle_pedidos.infra.repository.order

import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.FindOrderByIdGateway
import com.br.elton.tecnologia.controle_pedidos.domain.order.Order
import com.br.elton.tecnologia.controle_pedidos.domain.order.exeption.OrderNotFound
import org.springframework.stereotype.Service

@Service
class FindOrderByIdGatewayImpl(
    private val orderRepository: OrderRepository
): FindOrderByIdGateway {

    override fun execute(id: Long): Order =
        orderRepository.findById(id).orElseThrow { OrderNotFound(id.toString()) }
}