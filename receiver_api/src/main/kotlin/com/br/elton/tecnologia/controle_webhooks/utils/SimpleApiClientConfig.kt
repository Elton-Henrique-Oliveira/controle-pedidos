package com.br.elton.tecnologia.controle_webhooks.utils

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class SimpleApiClientConfig(
    @Value("\${app.http.client.base-url:}")
    private val baseUrl: String
) {

    @Bean
    fun simpleApiClient(): SimpleApiClient {
        val resolvedBase = if (baseUrl.isBlank()) "" else baseUrl
        return SimpleApiClient(resolvedBase)
    }
}

