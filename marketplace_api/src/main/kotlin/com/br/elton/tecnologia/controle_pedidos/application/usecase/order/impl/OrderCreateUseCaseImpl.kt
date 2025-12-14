package com.br.elton.tecnologia.controle_pedidos.application.usecase.order.impl

import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.CreateOrderGateway
import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.GenericWebhookDispatcher
import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.OrderCreateUseCase
import com.br.elton.tecnologia.controle_pedidos.domain.order.Order
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderCreatedDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import com.br.elton.tecnologia.controle_pedidos.domain.order.mapper.OrderMapper
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.StrategyConstants
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.order.OrderWebhookEvent
import org.springframework.stereotype.Service

@Service
class OrderCreateUseCaseImpl(
    private val createOrderGateway: CreateOrderGateway,
    private val genericWebhookDispatcher: GenericWebhookDispatcher,
): OrderCreateUseCase {
    override fun execute(orderCreatedDto: OrderCreatedDto): OrderResponseDto {

        val order = Order(
            storeId = orderCreatedDto.storeId,
            status = OrderStatus.CREATED,
            marketplace = Marketplace.MERCADO_LIVRE,
        )

        val createdOrder = createOrderGateway.execute(order)

        val responseDto = OrderMapper.toOrderResponseDto(
            order = createdOrder
        )

        val webhookEvent = OrderWebhookEvent(
            storeId = createdOrder.storeId,
            eventKey = StrategyConstants.ORDER_STATUS,
            event = WebhookEventsOptions.ORDER_CREATED,
            orderId = createdOrder.id ?: -1,
            extra = mapOf("eventOption" to WebhookEventsOptions.ORDER_CREATED.name)
        )

        genericWebhookDispatcher.execute(webhookEvent)

        return responseDto
    }
}