package com.br.elton.tecnologia.controle_pedidos.application.usecase.order

import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import org.springframework.stereotype.Component

@Component
class OrderStatusRuleResolver(
    private val rules: List<OrderStatusRule>
) {
    fun resolve(marketplace: Marketplace): OrderStatusRule {
        return rules.firstOrNull { it.supports(marketplace) }
            ?: throw IllegalStateException("No OrderStatusRule found for marketplace: $marketplace")
    }
}
