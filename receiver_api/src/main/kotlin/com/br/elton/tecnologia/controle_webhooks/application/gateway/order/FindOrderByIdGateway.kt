package com.br.elton.tecnologia.controle_webhooks.application.gateway.order

import com.br.elton.tecnologia.controle_webhooks.domain.order.dto.OrderResponseDto

fun interface FindOrderByIdGateway {

    fun execute(orderId: String): OrderResponseDto?
}