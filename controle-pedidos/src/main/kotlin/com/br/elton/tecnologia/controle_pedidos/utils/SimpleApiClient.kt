package com.br.elton.tecnologia.controle_pedidos.utils

import com.br.elton.tecnologia.controle_pedidos.loggerFor
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpMethod
import org.springframework.http.MediaType
import org.springframework.http.client.ClientHttpResponse
import org.springframework.web.client.RestClient

/**
 * Cliente HTTP simples baseado em Spring RestClient (Spring Framework 6+ / Boot 4).
 *
 * Objetivos:
 * - Configuração simples (baseUrl + headers padrão opcionais)
 * - Métodos utilitários GET/POST/PUT/DELETE
 * - Log básico de requisição/resposta
 * - Sem necessidade de herança/abstrações complexas
 */
class SimpleApiClient @JvmOverloads constructor(
    baseUrl: String = "",
    defaultHeaders: Map<String, String> = emptyMap()
) {
    private val log = loggerFor<SimpleApiClient>()

    private val client: RestClient = RestClient.builder()
        .apply { builder ->
            if (baseUrl.isNotBlank()) builder.baseUrl(baseUrl.trimEnd('/'))
            if (defaultHeaders.isNotEmpty()) {
                builder.defaultHeaders { headers ->
                    defaultHeaders.forEach { (k, v) -> headers.set(k, v) }
                }
            }
        }
        .requestInterceptor { request, body, execution ->
            val start = System.currentTimeMillis()
            try {
                if (body.isNotEmpty() == true && request.headers.contentType == null) {
                    request.headers.contentType = MediaType.APPLICATION_JSON
                }
                val response = execution.execute(request, body)
                val duration = System.currentTimeMillis() - start
                safeLog(request.method, request.uri.toString(), response, duration)
                response
            } catch (ex: Exception) {
                log.error("[http] erro durante chamada ${'$'}{request.method} ${'$'}{request.uri}", ex)
                throw ex
            }
        }
        .build()

    private fun safeLog(method: HttpMethod?, url: String, response: ClientHttpResponse, durationMs: Long) {
        try {
            val status = response.statusCode.value()
            log.info(mapOf(
                "method" to (method?.name() ?: "UNKNOWN"),
                "url" to url,
                "status" to status,
                "latency" to "$durationMs ms"
            ).toString())
        } catch (_: Exception) {
        }
    }

    private fun headersWith(extra: Map<String, String>?): (HttpHeaders) -> Unit = { headers ->
        extra?.forEach { (k, v) -> headers.set(k, v) }
    }

    fun <T : Any> get(path: String, responseType: Class<T>, headers: Map<String, String>? = null): T? =
        client.get()
            .uri(normalize(path))
            .headers(headersWith(headers))
            .retrieve()
            .body(responseType)

    fun <Req : Any, Res : Any> post(path: String, body: Req?, responseType: Class<Res>, headers: Map<String, String>? = null): Res? =
        client.post()
            .uri(normalize(path))
            .contentType(MediaType.APPLICATION_JSON)
            .headers(headersWith(headers))
            .let { if (body != null) it.body(body) else it }
            .retrieve()
            .body(responseType)

    fun <Req : Any, Res : Any> put(path: String, body: Req?, responseType: Class<Res>, headers: Map<String, String>? = null): Res? =
        client.put()
            .uri(normalize(path))
            .headers(headersWith(headers))
            .let { if (body != null) it.body(body) else it }
            .retrieve()
            .body(responseType)

    fun delete(path: String, headers: Map<String, String>? = null) {
        client.delete()
            .uri(normalize(path))
            .headers(headersWith(headers))
            .retrieve()
            .toBodilessEntity()
    }

    private fun normalize(path: String): String =
        if (path.startsWith("http://") || path.startsWith("https://")) path
        else if (path.startsWith("/")) path else "/$path"
}
