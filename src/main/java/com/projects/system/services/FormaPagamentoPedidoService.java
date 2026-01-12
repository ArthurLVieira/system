package com.projects.system.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projects.system.entities.FormaPagamentoPedido;
import com.projects.system.entities.pk.FormaPagamentoPedidoPK;
import com.projects.system.repositories.FormaPagamentoPedidoRepository;

@Service
public class FormaPagamentoPedidoService {

	@Autowired
	private FormaPagamentoPedidoRepository repository;

	public List<FormaPagamentoPedido> findAll() {
		return repository.findAll();
	}

	public FormaPagamentoPedido findById(FormaPagamentoPedidoPK id) {
		Optional<FormaPagamentoPedido> obj = repository.findById(id);
		return obj.get();
	}
}
