package com.projects.system.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projects.system.entities.FormaPagamento;
import com.projects.system.repositories.FormaPagamentoRepository;

@Service
public class FormaPagamentoService {

	@Autowired
	private FormaPagamentoRepository repository;

	public List<FormaPagamento> findAll() {
		return repository.findAll();
	}

	public FormaPagamento findById(long id) {
		Optional<FormaPagamento> obj = repository.findById(id);
		return obj.get();
	}

}
