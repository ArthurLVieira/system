package com.projects.system.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projects.system.entities.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}
