package com.vinho.domain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinho.application.dto.CategoriaRequestDTO;
import com.vinho.application.dto.CategoriaResponseDTO;

import com.vinho.domain.model.Categoria;

import com.vinho.domain.repository.CategoriaRepository;

@Service
public class CategoriaService {

	@Autowired //o Spring injeta o repositório automaticamente
	private CategoriaRepository categoriaRepository;
	
	//adicionar
	public CategoriaResponseDTO adicionar (CategoriaRequestDTO dto)
	{
		//chama o metodo de converter para entidade
		Categoria categoria = converterEntity(dto);
		
		categoriaRepository.save(categoria);
		
		CategoriaResponseDTO response = converterResponse(categoria);
		return (response);
	}
	
	//Listar
	//ListarPorId
	//Atualizar
	//Deletar
	
	
	//convertee dto em entity
	private Categoria converterEntity (CategoriaRequestDTO dto)
	{
		Categoria categoriaEntity = new Categoria();
		
		
		categoriaEntity.setNome(dto.getNome());
		categoriaEntity.setDescricao(dto.getDescricao());
		
		return categoriaEntity;
	}
	
	
	// converte Categoria entity em CategoriaResponseDTO
	private CategoriaResponseDTO converterResponse (Categoria entity)
	{
		CategoriaResponseDTO categoriaResponseDTO = new CategoriaResponseDTO();
		
		categoriaResponseDTO.setId(entity.getId());
		categoriaResponseDTO.setNome(entity.getNome());
		categoriaResponseDTO.setDescricao(entity.getDescricao());
		
		return categoriaResponseDTO;
	}
}
