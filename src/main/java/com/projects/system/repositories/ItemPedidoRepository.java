package com.projects.system.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projects.system.entities.ItemPedido;
import com.projects.system.entities.pk.ItemPedidoPK;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, ItemPedidoPK> {

}
