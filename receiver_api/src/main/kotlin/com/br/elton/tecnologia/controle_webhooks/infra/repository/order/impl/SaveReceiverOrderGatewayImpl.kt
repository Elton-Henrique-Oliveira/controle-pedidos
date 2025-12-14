package com.br.elton.tecnologia.controle_webhooks.infra.repository.order.impl

import com.br.elton.tecnologia.controle_webhooks.application.gateway.order.SaveReceiverOrderGateway
import com.br.elton.tecnologia.controle_webhooks.domain.order.ReceiverOrder
import com.br.elton.tecnologia.controle_webhooks.infra.repository.order.ReceiverOrderRepository
import org.springframework.stereotype.Service

@Service
class SaveReceiverOrderGatewayImpl(
    private val receiverOrderRepository: ReceiverOrderRepository
) : SaveReceiverOrderGateway{

    override fun execute(receiverOrder: ReceiverOrder) {
        receiverOrderRepository.save(receiverOrder)
    }
}