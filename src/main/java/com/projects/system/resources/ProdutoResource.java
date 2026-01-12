package com.projects.system.resources;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projects.system.entities.Produto;
import com.projects.system.repositories.ProdutoRepository;
import com.projects.system.services.ProdutoService;

@RestController
@RequestMapping(value = "/products")
public class ProdutoResource {

	private final ProdutoRepository repository;

	@Autowired
	private ProdutoService service;

	public ProdutoResource(ProdutoRepository repository) {
		this.repository = repository;
	}

	@GetMapping
	public ResponseEntity<List<Produto>> findAll() {
		List<Produto> list = service.findAll();
		return ResponseEntity.ok().body(list);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<Produto> findById(@PathVariable long id) {
		Produto produto = service.findById(id);
		return ResponseEntity.ok().body(produto);
	}
}
