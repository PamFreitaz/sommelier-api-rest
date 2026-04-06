package com.vinho.application.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.vinho.application.dto.CategoriaRequestDTO;
import com.vinho.application.dto.CategoriaResponseDTO;
import com.vinho.domain.service.CategoriaService;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
	
	@Autowired  //injeção da independencia
	private CategoriaService categoriaService;

	@PostMapping
	public ResponseEntity<CategoriaResponseDTO>adicionarCategoria (@RequestBody CategoriaRequestDTO dto)
	{
		CategoriaResponseDTO categoria = categoriaService.adicionar(dto);
				return ResponseEntity.ok(categoria);
	}
	
	
}
