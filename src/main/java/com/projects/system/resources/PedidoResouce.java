package com.projects.system.resources;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projects.system.entities.Pedido;
import com.projects.system.repositories.PedidoRepository;
import com.projects.system.services.PedidoService;

@RestController
@RequestMapping(value = "/orders")
public class PedidoResouce {

	private final PedidoRepository repository;

	@Autowired
	private PedidoService service;

	public PedidoResouce(PedidoRepository repository) {
		this.repository = repository;
	}

	@GetMapping
	public ResponseEntity<List<Pedido>> findAll() {
		List<Pedido> list = service.findAll();
		return ResponseEntity.ok().body(list);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<Pedido> findById(@PathVariable long id) {
		Pedido pedido = service.findById(id);
		return ResponseEntity.ok().body(pedido);
	}

}
