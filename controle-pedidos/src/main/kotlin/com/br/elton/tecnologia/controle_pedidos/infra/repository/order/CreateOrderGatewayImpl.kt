package com.br.elton.tecnologia.controle_pedidos.infra.repository.order

import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.CreateOrderGateway
import com.br.elton.tecnologia.controle_pedidos.domain.order.Order
import org.springframework.stereotype.Service

@Service
class CreateOrderGatewayImpl(
    private val orderRepository: OrderRepository
): CreateOrderGateway{

    override fun execute(order: Order): Order {
        return orderRepository.save(order)
    }
}