package com.projects.system.resources;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projects.system.entities.FormaPagamento;
import com.projects.system.repositories.FormaPagamentoRepository;
import com.projects.system.services.FormaPagamentoService;

@RestController
@RequestMapping(value = "/paymentmethod")
public class FormaPagamentoResource {

	private final FormaPagamentoRepository repository;

	@Autowired
	private FormaPagamentoService service;

	public FormaPagamentoResource(FormaPagamentoRepository repository) {
		this.repository = repository;
	}

	@GetMapping
	public ResponseEntity<List<FormaPagamento>> findAll() {
		List<FormaPagamento> list = service.findAll();
		return ResponseEntity.ok().body(list);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<FormaPagamento> findByID(@PathVariable long id) {
		FormaPagamento formaPagamento = service.findById(id);
		return ResponseEntity.ok().body(formaPagamento);
	}

}
