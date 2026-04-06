package com.vinho.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vinho.domain.model.Categoria;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

	//IgnoreCase = ignorando maiúsculo e minúsculo
	List<Categoria>findByNomeIgnoreCase(String nome);
}
