package com.projects.system.resources;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.projects.system.entities.FormaPagamentoPedido;
import com.projects.system.entities.pk.FormaPagamentoPedidoPK;
import com.projects.system.repositories.FormaPagamentoPedidoRepository;
import com.projects.system.services.FormaPagamentoPedidoService;

@RestController
@RequestMapping(value = "orderpayment")
public class FormaPagamentoPedidoResource {

	private final FormaPagamentoPedidoRepository repository;

	@Autowired
	private FormaPagamentoPedidoService service;

	public FormaPagamentoPedidoResource(FormaPagamentoPedidoRepository repository) {
		this.repository = repository;
	}

	@GetMapping
	public ResponseEntity<List<FormaPagamentoPedido>> findAll() {
		List<FormaPagamentoPedido> list = service.findAll();
		return ResponseEntity.ok().body(list);
	}

	@GetMapping(value = "{id}")
	public ResponseEntity<FormaPagamentoPedido> findById(@RequestParam FormaPagamentoPedidoPK id) {
		FormaPagamentoPedido formaPagamentoPedido = service.findById(id);
		return ResponseEntity.ok().body(formaPagamentoPedido);
	}

}
