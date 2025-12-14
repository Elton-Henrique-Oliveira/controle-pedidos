package com.br.elton.tecnologia.controle_webhooks.infra.client.order

import com.br.elton.tecnologia.controle_webhooks.domain.order.dto.OrderResponseDto
import com.br.elton.tecnologia.controle_webhooks.utils.SimpleApiClient
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
class FindOrderByIdClientImpl(
    private val simpleApiClient: SimpleApiClient,
    @Value("\${client.order-service.base-url}")
    private val baseUrl: String
) : FindOrderByIdClient {

    override fun execute(orderId: String): OrderResponseDto? {
        val url = "$baseUrl/$orderId"
        val response = simpleApiClient.get(url, OrderResponseDto::class.java)

        return response
    }
}