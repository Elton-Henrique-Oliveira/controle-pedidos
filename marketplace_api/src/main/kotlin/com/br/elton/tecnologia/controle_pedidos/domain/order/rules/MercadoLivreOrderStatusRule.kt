package com.br.elton.tecnologia.controle_pedidos.domain.order.rules

import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.OrderStatusRule
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import com.br.elton.tecnologia.controle_pedidos.domain.order.exeption.InvalidOrderStatusTransition
import org.springframework.stereotype.Component

@Component
class MercadoLivreOrderStatusRule : OrderStatusRule {

    private val allowedTransitions: Map<OrderStatus, Set<OrderStatus>> = mapOf(
        OrderStatus.CREATED to setOf(OrderStatus.PAID),
        OrderStatus.PAID to setOf(OrderStatus.PENDING_BILLING),
        OrderStatus.PENDING_BILLING to setOf(OrderStatus.BILLED),
        OrderStatus.BILLED to setOf(OrderStatus.READY),
        OrderStatus.READY to setOf(OrderStatus.SHIPPED),
        OrderStatus.SHIPPED to emptySet(),
    )

    override fun supports(marketplace: Marketplace): Boolean = marketplace == Marketplace.MERCADO_LIVRE

    override fun validate(current: OrderStatus, next: OrderStatus) {
        if (current == next) return
        val nextAllowed = allowedTransitions[current] ?: emptySet()
        if (!nextAllowed.contains(next)) {
            throw InvalidOrderStatusTransition(null, current, next)
        }
    }

    override fun orderedStatuses(): List<OrderStatus> {
        val allDestinations = allowedTransitions.values.flatten().toSet()
        val start = allowedTransitions.keys.firstOrNull { it !in allDestinations } ?: allowedTransitions.keys.firstOrNull()
        ?: return emptyList()

        val visited = linkedSetOf<OrderStatus>()
        fun dfs(node: OrderStatus) {
            if (!visited.add(node)) return
            val nexts = allowedTransitions[node]?.toList()?.sortedBy { it.ordinal } ?: emptyList()
            for (n in nexts) dfs(n)
        }

        dfs(start)

        val allNodes = allowedTransitions.keys + allDestinations
        for (node in allNodes) dfs(node)

        return visited.toList()
    }
}
