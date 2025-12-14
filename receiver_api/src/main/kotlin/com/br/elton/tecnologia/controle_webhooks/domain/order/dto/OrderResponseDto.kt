package com.br.elton.tecnologia.controle_webhooks.domain.order.dto

import com.br.elton.tecnologia.controle_webhooks.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_webhooks.domain.order.enums.OrderStatus
import com.fasterxml.jackson.annotation.JsonIgnoreProperties

@JsonIgnoreProperties(ignoreUnknown = true)
data class OrderResponseDto (
    val id: Long,
    val storeId: String,
    val status: OrderStatus,
    val marketplace: Marketplace,
)