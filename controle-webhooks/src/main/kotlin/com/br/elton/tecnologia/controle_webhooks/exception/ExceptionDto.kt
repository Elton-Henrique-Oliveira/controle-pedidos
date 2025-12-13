package com.br.elton.tecnologia.controle_webhooks.exception

import com.fasterxml.jackson.annotation.JsonProperty
import java.util.UUID

data class ExceptionDto(
    @JsonProperty("httpStatus")
    val httpStatus: Int,
    @JsonProperty("internalCode")
    val internalCode: String,
    @JsonProperty("message")
    val message: String,
    @JsonProperty("friendlyMessage")
    val friendlyMessage: String?,
    @JsonProperty("internalTraceId")
    val internalTraceId: UUID,
    @JsonProperty("type")
    val type: ExceptionType,
)
