package com.br.elton.tecnologia.controle_webhooks

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ReceiverApiApplication

fun main(args: Array<String>) {
	runApplication<ReceiverApiApplication>(*args)
}
