package com.br.elton.tecnologia.controle_pedidos.domain.webhooks

import com.br.elton.tecnologia.controle_pedidos.domain.store.Store
import com.br.elton.tecnologia.controle_pedidos.domain.order.enums.OrderStatus
import jakarta.persistence.*

@Entity
@Table(name = "webhooks")
data class Webhook(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var event: OrderStatus,

    @Column(nullable = false)
    var callbackUrl: String,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    var store: Store
)
