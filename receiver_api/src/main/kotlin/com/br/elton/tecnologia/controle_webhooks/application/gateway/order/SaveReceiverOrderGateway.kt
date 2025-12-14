package com.br.elton.tecnologia.controle_webhooks.application.gateway.order

import com.br.elton.tecnologia.controle_webhooks.domain.order.ReceiverOrder

fun interface SaveReceiverOrderGateway {

    fun execute(receiverOrder: ReceiverOrder)
}