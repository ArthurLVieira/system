package com.projects.system.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projects.system.entities.FormaPagamentoPedido;
import com.projects.system.entities.pk.FormaPagamentoPedidoPK;

public interface FormaPagamentoPedidoRepository extends JpaRepository<FormaPagamentoPedido, FormaPagamentoPedidoPK> {

}
