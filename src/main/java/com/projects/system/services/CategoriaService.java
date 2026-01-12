package com.projects.system.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.projects.system.entities.Categoria;
import com.projects.system.repositories.CategoriaRepository;
import com.projects.system.services.exceptions.DatabaseException;
import com.projects.system.services.exceptions.NotFoundException;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CategoriaService {

	@Autowired
	private CategoriaRepository repository;

	public List<Categoria> findAll() {
		return repository.findAll();
	}

	public Categoria findById(long id) {
		Optional<Categoria> obj = repository.findById(id);
		return obj.get();
	}

	public Categoria insert(Categoria obj) {
		return repository.save(obj);
	}

	public void delete(long id) {
		try {
			repository.deleteById(id);
		} catch (EmptyResultDataAccessException e) {
			throw new NotFoundException(id);
		} catch (DataIntegrityViolationException e) {
			throw new DatabaseException(e.getMessage());
		}
	}

	public Categoria update(long id, Categoria obj) {
		try {
			Categoria entidade = repository.getReferenceById(id);
			updateData(entidade, obj);
			return repository.save(entidade);
		} catch (EntityNotFoundException e) {
			throw new NotFoundException(e.getMessage());
		}
	}

	private void updateData(Categoria entidade, Categoria obj) {
		entidade.setNome(obj.getNome());

	}
}
