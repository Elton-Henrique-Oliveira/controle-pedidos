package com.br.elton.tecnologia.controle_pedidos.domain.order.exeption

import com.br.elton.tecnologia.controle_pedidos.exception.DefaultException
import com.br.elton.tecnologia.controle_pedidos.exception.ExceptionType
import java.util.UUID

class InvalidOrderStatusTransition(
    id: String? = null,
) : DefaultException(
    httpStatus = 404,
    internalCode = "ERR_ORDER_002",
    message = "Order not found for id: $id",
    friendlyMessage = "Pedido não encontrado para o id: $id",
    internalTraceId = UUID.randomUUID(),
    type = ExceptionType.VALIDATION,
)
