package com.br.elton.tecnologia.controle_pedidos.infra.repository.webhooks.logs

import com.br.elton.tecnologia.controle_pedidos.domain.webhooks.WebhookLogs
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository


@Repository
interface WebhookLogsRepository : JpaRepository<WebhookLogs, Long>