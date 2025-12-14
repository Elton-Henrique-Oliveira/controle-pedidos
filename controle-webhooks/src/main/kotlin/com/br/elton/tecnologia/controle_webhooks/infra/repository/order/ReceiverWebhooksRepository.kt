package com.br.elton.tecnologia.controle_webhooks.infra.repository.order

import com.br.elton.tecnologia.controle_webhooks.domain.order.ReceiverWebhooks
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ReceiverWebhooksRepository : JpaRepository<ReceiverWebhooks, Long>