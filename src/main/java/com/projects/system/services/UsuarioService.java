package com.projects.system.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.projects.system.entities.Usuario;
import com.projects.system.repositories.UsuarioRepository;
import com.projects.system.services.exceptions.DatabaseException;
import com.projects.system.services.exceptions.NotFoundException;

import jakarta.persistence.EntityNotFoundException;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository repository;

	public List<Usuario> findAll() {
		return repository.findAll();
	}

	public Usuario findById(long id) {
		Optional<Usuario> obj = repository.findById(id);
		return obj.orElseThrow(() -> new NotFoundException(obj));
	}

	public Usuario insert(Usuario usuario) {
		return repository.save(usuario);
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

	public Usuario update(long id, Usuario obj) {
		try {
			Usuario entidade = repository.getReferenceById(id);
			updateData(entidade, obj);
			return repository.save(entidade);
		} catch (EntityNotFoundException e) {
			throw new NotFoundException(e.getMessage());
		}
	}

	private void updateData(Usuario entidade, Usuario obj) {
		entidade.setNome(obj.getNome());
		entidade.setEmail(obj.getEmail());
		entidade.setTelefone(obj.getTelefone());

	}
}
