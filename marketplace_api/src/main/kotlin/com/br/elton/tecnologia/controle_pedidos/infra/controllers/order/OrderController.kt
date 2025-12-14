package com.br.elton.tecnologia.controle_pedidos.infra.controllers.order

import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.ListStatusByMarketplaceUseCase
import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.OrderCreateUseCase
import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.OrderFindUseCase
import com.br.elton.tecnologia.controle_pedidos.application.usecase.order.OrderUpdateUseCase
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderCreatedDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.dto.OrderResponseDto
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.Marketplace
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.servlet.support.ServletUriComponentsBuilder

@RestController
@RequestMapping("/orders")
class OrderController(
    private val orderCreateUseCase: OrderCreateUseCase,
    private val orderFindUseCase: OrderFindUseCase,
    private val orderUpdateUseCase: OrderUpdateUseCase,
    private val listStatusByMarketplaceUseCase: ListStatusByMarketplaceUseCase,
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createOrder(
        @RequestBody orderCreatedDto: OrderCreatedDto
    ): ResponseEntity<OrderResponseDto> {
        val result = orderCreateUseCase.execute(orderCreatedDto)
        val location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/orders/{id}")
            .buildAndExpand(result.id)
            .toUri()
        return ResponseEntity.created(location).body(result)
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    fun getOrder(
        @PathVariable id: String,
    ): ResponseEntity<OrderResponseDto>{
        val result = orderFindUseCase.execute(id.toLong())
        return ResponseEntity.ok(result)
    }

    @PatchMapping("/{id}/status")
    @ResponseStatus(HttpStatus.OK)
    fun updateOrderStatus(
        @PathVariable id: String,
        @RequestBody orderStatus: OrderStatus
    ): ResponseEntity<OrderResponseDto>{
        val result = orderUpdateUseCase.execute(id.toLong(), orderStatus)
        return ResponseEntity.ok(result)
    }

    @GetMapping("/status/{marketplace}")
    @ResponseStatus(HttpStatus.OK)
    fun getStatusByMarketplace(
        @PathVariable marketplace: Marketplace,
    ): ResponseEntity<List<OrderStatus>>{
        val result = listStatusByMarketplaceUseCase.execute(marketplace)
        return ResponseEntity.ok(result)
    }
}