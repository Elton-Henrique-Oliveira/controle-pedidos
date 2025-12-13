package com.br.elton.tecnologia.controle_pedidos.infra.repository.webhooks

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.Webhook
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface WebhookRepository : JpaRepository<Webhook, Long> {

    fun findByStoreId(storeId: Long): List<Webhook>
}
