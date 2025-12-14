package com.br.elton.tecnologia.controle_pedidos.application.usecase.order.impl

import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.FindOrderByIdGateway
import com.br.elton.tecnologia.controle_pedidos.application.gateway.order.UpdateOrderGateway
import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.GenericWebhookDispatcher
import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.OrderStatusRuleResolver
import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.OrderUpdateUseCase
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import com.br.elton.tecnologia.controle_pedidos.domain.order.exeption.OrderNotFound
import com.br.elton.tecnologia.controle_pedidos.domain.order.mapper.OrderMapper
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.StrategyConstants
import com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks.order.OrderWebhookEvent
import org.springframework.stereotype.Service

@Service
class OrderUpdateUseCaseImpl(
    private val findOrderByIdGateway: FindOrderByIdGateway,
    private val updateOrderGateway: UpdateOrderGateway,
    private val genericWebhookDispatcher: GenericWebhookDispatcher,
    private val orderStatusRuleResolver: OrderStatusRuleResolver,
): OrderUpdateUseCase {

    override fun execute(id: Long, status: OrderStatus): OrderResponseDto {

        val order = findOrderByIdGateway.execute(id) ?: throw OrderNotFound(id.toString())

        val rule = orderStatusRuleResolver.resolve(order.marketplace)
        rule.validate(order.status, status)

        val updated = updateOrderGateway.execute(order.copy(status = status))

        val eventStatus = when (status) {
            OrderStatus.PAID -> WebhookEventsOptions.ORDER_PAID
            OrderStatus.PENDING_BILLING -> WebhookEventsOptions.ORDER_PENDING_BILLING
            OrderStatus.BILLED -> WebhookEventsOptions.ORDER_BILLED
            OrderStatus.READY -> WebhookEventsOptions.ORDER_READY
            OrderStatus.SHIPPED -> WebhookEventsOptions.ORDER_SHIPPED
            else -> WebhookEventsOptions.ORDER_CREATED
        }

        val webhookEvent = OrderWebhookEvent(
            storeId = updated.storeId,
            eventKey = StrategyConstants.ORDER_STATUS,
            event = eventStatus,
            orderId = updated.id ?: -1,
            extra = mapOf("eventOption" to eventStatus.name)
        )

        genericWebhookDispatcher.execute(webhookEvent)

        return OrderMapper.toOrderResponseDto(updated)
    }
}