package com.projects.system.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projects.system.entities.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
