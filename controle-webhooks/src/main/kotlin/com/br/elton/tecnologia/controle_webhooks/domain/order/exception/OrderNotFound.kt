package com.br.elton.tecnologia.controle_webhooks.domain.order.exception

import com.br.elton.tecnologia.controle_webhooks.exception.DefaultException
import com.br.elton.tecnologia.controle_webhooks.exception.ExceptionType
import java.util.UUID

class OrderNotFound (
    id: String? = null,
) : DefaultException(
    httpStatus = 404,
    internalCode = "ERR_ORDER_001",
    message = "Order not found for the id: $id",
    friendlyMessage = "Pedido não encontrado para o id: $id",
    internalTraceId = UUID.randomUUID(),
    type = ExceptionType.VALIDATION,
)
