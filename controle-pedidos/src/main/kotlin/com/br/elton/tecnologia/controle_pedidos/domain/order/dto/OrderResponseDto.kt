package com.br.elton.tecnologia.controle_pedidos.domain.order.dto

import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus

data class OrderResponseDto (
    val id: Long,
    val storeId: String,
    val status: OrderStatus,
    val marketplace: Marketplace,
)