package com.br.elton.projeto_versionamento_api.utils

import com.br.elton.projeto_versionamento_api.loggerFor
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.HttpMethod
import org.springframework.http.HttpStatus
import org.springframework.http.client.BufferingClientHttpRequestFactory
import org.springframework.http.client.ClientHttpRequestInterceptor
import org.springframework.http.client.ClientHttpResponse
import org.springframework.http.client.SimpleClientHttpRequestFactory
import org.springframework.web.client.ResponseErrorHandler
import org.springframework.web.client.RestClientException
import org.springframework.web.client.RestTemplate
import java.io.IOException
import java.net.URI

abstract class AbstractWebClient(
    private val baseUrl: String,
) {
    @Value("\${spring.profiles.active}")
    private lateinit var profile: String

    private val log = loggerFor<AbstractWebClient>()

    private fun headerAndLoggingInterceptor(defaultHeaders: Map<String, String>?): ClientHttpRequestInterceptor {
        return ClientHttpRequestInterceptor { request, body, execution ->
            defaultHeaders?.forEach { (k, v) ->
                request.headers.set(k, v)
            }

            val start = System.currentTimeMillis()
            val response = execution.execute(request, body)
            val duration = System.currentTimeMillis() - start

            try {
                val logData = mapOf(
                    "method" to (request.method?.toString() ?: "UNKNOWN"),
                    "url" to (baseUrl.trimEnd('/') + request.uri.path),
                    "latency" to "${duration}ms",
                    "status" to response.statusCode.value(),
                    "headers" to request.headers.toSingleValueMap().toString()
                )
                log.info(logData.toString())
            } catch (ex: Exception) {
                log.error("[log] - erro ao montar log do request", ex)
            }

            response
        }
    }

    fun getRestTemplate(defaultHeaders: Map<String, String>? = null): RestTemplate {
        val requestFactory = BufferingClientHttpRequestFactory(SimpleClientHttpRequestFactory())
        val restTemplate = RestTemplate(requestFactory)

        restTemplate.interceptors.add(headerAndLoggingInterceptor(defaultHeaders))
        restTemplate.errorHandler = object : ResponseErrorHandler {
            override fun hasError(response: ClientHttpResponse): Boolean {
                val series = HttpStatus.Series.valueOf(response.statusCode.value())
                return series == HttpStatus.Series.CLIENT_ERROR || series == HttpStatus.Series.SERVER_ERROR
            }

            @Suppress("DEPRECATION")
            @Throws(IOException::class)
            override fun handleError(response: ClientHttpResponse) {
                throw mapError(response)
            }

            @Throws(IOException::class)
            override fun handleError(url: URI, method: HttpMethod, response: ClientHttpResponse) {
                throw mapError(response)
            }
        }

        return restTemplate
    }

    abstract fun mapError(response: ClientHttpResponse): RestClientException
}