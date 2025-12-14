package com.br.elton.tecnologia.controle_webhooks.infra.client.order

import com.br.elton.tecnologia.controle_webhooks.domain.order.dto.OrderResponseDto

fun interface FindOrderByIdClient {

    fun execute(orderId: String): OrderResponseDto?
}