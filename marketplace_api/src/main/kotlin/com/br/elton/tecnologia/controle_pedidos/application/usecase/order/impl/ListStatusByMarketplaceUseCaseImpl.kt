package com.br.elton.tecnologia.controle_pedidos.application.usecase.order.impl

import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.ListStatusByMarketplaceUseCase
import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.OrderStatusRuleResolver
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import org.springframework.stereotype.Service

@Service
class ListStatusByMarketplaceUseCaseImpl(
    private val orderStatusRuleResolver: OrderStatusRuleResolver,
) : ListStatusByMarketplaceUseCase{

    override fun execute(marketplace: Marketplace): List<OrderStatus> {
        val rule = orderStatusRuleResolver.resolve(marketplace)
        return rule.orderedStatuses()
    }
}