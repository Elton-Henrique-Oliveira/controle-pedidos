package com.br.elton.tecnologia.controle_pedidos.domain.order.exeption

import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import com.br.elton.tecnologia.controle_pedidos.exception.DefaultException
import com.br.elton.tecnologia.controle_pedidos.exception.ExceptionType
import java.util.UUID

class InvalidOrderStatusTransition(
    id: String? = null,
    current: OrderStatus,
    next: OrderStatus,
) : DefaultException(
    httpStatus = 400,
    internalCode = "ERR_ORDER_002",
    message = "Invalid order status transition from ${current.name} to ${next.name}.",
    friendlyMessage = "Transição de status inválida de ${current.name} para ${next.name}.",
    internalTraceId = UUID.randomUUID(),
    type = ExceptionType.VALIDATION,
)
