package com.br.elton.tecnologia.controle_pedidos.infra.repository.order

import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.UpdateOrderGateway
import com.br.elton.tecnologia.controle_pedidos.domain.order.Order
import org.springframework.stereotype.Service

@Service
class UpdateOrderGatewayImpl(
    private val orderRepository: OrderRepository
): UpdateOrderGateway {

    override fun execute(order: Order): Order {
        return orderRepository.save(order)
    }
}