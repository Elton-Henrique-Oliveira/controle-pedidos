package com.br.elton.tecnologia.controle_pedidos.infra.repository.order

import com.br.elton.tecnologia.controle_pedidos.domain.order.Order
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface OrderRepository : JpaRepository<Order, Long> {

    fun findByStoreId(storeId: String): List<Order>
}