package com.br.elton.projeto_versionamento_api.exception

import com.br.elton.projeto_versionamento_api.loggerFor
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import reactor.core.publisher.Mono
import java.util.UUID

@ControllerAdvice
class ControllerAdvice(
    @Value("\${spring.profiles.active:local}")
    private val profile: String,
) {
    private val log = loggerFor<ControllerAdvice>()

    @ExceptionHandler(DefaultException::class)
    fun handleDefaultException(ex: DefaultException): Mono<ResponseEntity<ExceptionDto>> {
        log.error(ex.toString(), ex)
        return Mono.just(ResponseEntity.status(ex.httpStatus).body(ex.toExceptionDto()))
    }

    @ExceptionHandler(Exception::class)
    fun handleGenericException(ex: Exception): Mono<ResponseEntity<ExceptionDto>> {
        val detailedMessage = ex.message ?: noDetailsMessage

        val error =
            DefaultException(
                httpStatus = 500,
                message = detailedMessage,
                internalCode = "ERR_DFL_500",
                friendlyMessage = "Ocorreu um erro inesperado na aplicação",
                internalTraceId = UUID.randomUUID(),
                type = ExceptionType.UNEXPECTED,
            )
        log.error(error.toString(), ex)
        return Mono.just(ResponseEntity.status(error.httpStatus).body(error.toExceptionDto()))
    }
}
