package com.br.elton.tecnologia.controle_pedidos.infra.repository.store

import com.br.elton.tecnologia.controle_pedidos.domain.store.Store
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface StoreRepository : JpaRepository<Store, Long>
