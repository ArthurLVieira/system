package com.projects.system.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projects.system.entities.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}
