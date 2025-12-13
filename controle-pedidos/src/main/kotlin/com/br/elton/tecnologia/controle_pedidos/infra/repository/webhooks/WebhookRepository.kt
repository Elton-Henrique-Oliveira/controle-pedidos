package com.br.elton.tecnologia.controle_pedidos.infra.repository.webhooks

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook
import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.enums.WebhookEventsOptions
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface WebhookRepository : JpaRepository<Webhook, Long> {

    fun findByStoreId(storeId: String): List<Webhook>

    fun findByStoreIdAndEvent(storeId: String, event: WebhookEventsOptions): Webhook?
}
