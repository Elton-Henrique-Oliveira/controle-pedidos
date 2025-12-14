package com.br.elton.tecnologia.controle_webhooks.domain.order.mapper

import com.br.elton.tecnologia.controle_webhooks.domain.order.ReceiverOrder
import com.br.elton.tecnologia.controle_webhooks.domain.order.dto.OrderResponseDto

object ReceiverOrderMapper {

    fun toReceiverOrder(orderResponseDto: OrderResponseDto) : ReceiverOrder {
        return ReceiverOrder(
            orderId = orderResponseDto.id,
            storeId = orderResponseDto.storeId,
            status = orderResponseDto.status,
            marketplace = orderResponseDto.marketplace
        )
    }
}