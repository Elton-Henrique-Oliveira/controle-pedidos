package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.exeption

import com.br.elton.tecnologia.controle_pedidos.exception.DefaultException
import com.br.elton.tecnologia.controle_pedidos.exception.ExceptionType
import java.util.UUID

class WebhookNotFound (
    id: String? = null,
) : DefaultException(
    httpStatus = 404,
    internalCode = "ERR_WEBHOOK_001",
    message = "Webhook not found for the storeId: $id",
    friendlyMessage = "Webhook não encontrado para o storeId: $id",
    internalTraceId = UUID.randomUUID(),
    type = ExceptionType.VALIDATION,
)
