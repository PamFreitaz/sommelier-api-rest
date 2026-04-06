package com.vinho.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vinho.domain.model.Vinho;
import java.util.List;


@Repository
public interface VinhoRepository extends JpaRepository<Vinho, Long>{

	List<Vinho> findByPais(String pais);
	List<Vinho> findByPrecoBetween(Double precoMinimo, Double precoMaximo);
	List<Vinho> findByNomeContainingIgnoreCase(String nome);
}
