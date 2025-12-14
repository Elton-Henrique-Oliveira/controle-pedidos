package com.br.elton.tecnologia.controle_pedidos.domain.webhooks.exeption

import com.br.elton.tecnologia.controle_pedidos.exception.DefaultException
import com.br.elton.tecnologia.controle_pedidos.exception.ExceptionType
import java.util.*

class WebhookNotFoundByStoreIdAndEvent (
    storeId: String? = null,
    event: String? = null,
) : DefaultException(
    httpStatus = 404,
    internalCode = "ERR_WEBHOOK_002",
    message = "Webhook not found for the storeId: $storeId and event: $event",
    friendlyMessage = "Webhook não encontrado para o storeId: $storeId e event: $event",
    internalTraceId = UUID.randomUUID(),
    type = ExceptionType.VALIDATION,
)
