package com.br.elton.tecnologia.controle_pedidos.infra.client.webhooks

import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.FindWebhookByStoreIdAndEventGateway
import com.br.elton.tecnologia.controle_pedidos.application.gateway.webhooks.GenericWebhookDispatcher
import com.br.elton.tecnologia.controle_pedidos.utils.SimpleApiClient
import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Primary
import org.springframework.stereotype.Service
import java.util.concurrent.CompletableFuture

@Primary
@Service
class DefaultWebhookDispatcherClient(
    private val findWebhookByStoreIdAndEventGateway: FindWebhookByStoreIdAndEventGateway,
    private val simpleApiClient: SimpleApiClient,
    private val strategies: Map<String, WebhookPayloadMapper>
) : GenericWebhookDispatcher {

    private val logger = LoggerFactory.getLogger(DefaultWebhookDispatcherClient::class.java)

    override fun execute(event: WebhookEvent) {
        val strategy = strategies[event.eventKey]
        if (strategy == null) {
            logger.warn("No webhook strategy found for eventKey='{}'. Aborting dispatch.", event.eventKey)
            return
        }

        val webhook = try {
            findWebhookByStoreIdAndEventGateway.execute(event.storeId, event.event)
        } catch (_: Exception) {
            logger.warn("Failed to find webhooks for storeId={} eventKey={}", event.storeId, event.event)
            return
        }

        if (webhook == null || webhook.callbackUrl == null) {
            logger.debug("No webhooks found for storeId={} eventKey={}", event.storeId, event.event)
            return
        }

        val payload = try {
            strategy.buildPayload(event)
        } catch (ex: Exception) {
            logger.warn("Strategy failed to build payload for eventKey={} storeId={}: {}", event.event, event.storeId, ex.message)
            logger.debug("Payload build exception", ex)
            return
        }

        val headers = strategy.headers(event)
        val url = webhook.callbackUrl!!

        CompletableFuture.runAsync {
            println(payload)
            try {
                val response = simpleApiClient.post(url, payload, String::class.java, headers)
                logger.debug("Webhook response: {}", response)
                logger.info("Webhook dispatched to {} for (storeId={}, eventKey={})", url, event.storeId, event.event)
            } catch (ex: Exception) {
                logger.warn("Failed to dispatch webhook to {} for storeId={} eventKey={}: {}", url, event.storeId, event.event, ex.message)
                logger.debug("Dispatch exception", ex)
            }
        }

        logger.info("Queued webhook dispatch to {} for (storeId={}, eventKey={})", url, event.storeId, event.event)
    }
}