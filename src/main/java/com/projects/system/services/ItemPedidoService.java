package com.projects.system.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projects.system.entities.ItemPedido;
import com.projects.system.entities.pk.ItemPedidoPK;
import com.projects.system.repositories.ItemPedidoRepository;

@Service
public class ItemPedidoService {

	@Autowired
	private ItemPedidoRepository repository;

	public List<ItemPedido> findAll() {
		return repository.findAll();
	}

	public ItemPedido findById(ItemPedidoPK id) {
		Optional<ItemPedido> obj = repository.findById(id);
		return obj.get();
	}

}
