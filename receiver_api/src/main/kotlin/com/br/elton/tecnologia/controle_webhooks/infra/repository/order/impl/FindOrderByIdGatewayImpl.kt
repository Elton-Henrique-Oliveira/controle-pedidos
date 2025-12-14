package com.br.elton.tecnologia.controle_webhooks.infra.repository.order.impl

import com.br.elton.tecnologia.controle_webhooks.application.gateway.order.FindOrderByIdGateway
import com.br.elton.tecnologia.controle_webhooks.domain.order.dto.OrderResponseDto
import com.br.elton.tecnologia.controle_webhooks.infra.client.order.FindOrderByIdClient
import org.springframework.stereotype.Service

@Service
class FindOrderByIdGatewayImpl (
    private val findOrderByIdClient: FindOrderByIdClient
) : FindOrderByIdGateway {

    override fun execute(orderId: String): OrderResponseDto? {
        return findOrderByIdClient.execute(orderId)
    }
}