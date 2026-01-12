package com.projects.system.resources;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projects.system.entities.ItemPedido;
import com.projects.system.entities.pk.ItemPedidoPK;
import com.projects.system.repositories.ItemPedidoRepository;
import com.projects.system.services.ItemPedidoService;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping(value = "/orderitens")
public class ItemPedidoResource {

	private final ItemPedidoRepository repository;
	
	@Autowired
	private ItemPedidoService service;
	
	public ItemPedidoResource(ItemPedidoRepository repository) {
		this.repository = repository;
	}
	
	@GetMapping
	public ResponseEntity<List<ItemPedido>> findAll() {
		List<ItemPedido> list = service.findAll();
		return ResponseEntity.ok().body(list);
	}
	
	@GetMapping(value =  "{id}")
	public ResponseEntity<ItemPedido> findById(@RequestParam ItemPedidoPK id) {
		ItemPedido itemPedido = service.findById(id);
		return ResponseEntity.ok().body(itemPedido);
	}
	
	
}
