package com.vinho.application.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.vinho.application.dto.VinhoRequestDTO;
import com.vinho.application.dto.VinhoResponseDTO;
import com.vinho.domain.service.VinhoService;

@RestController 
@RequestMapping("/vinhos")
public class VinhoController {

	@Autowired //injeção da independencia
	private VinhoService vinhoService;
	
	@PostMapping
	public ResponseEntity<VinhoResponseDTO>adicionarVinho(@RequestBody VinhoRequestDTO dto)
	{
		VinhoResponseDTO vinho = vinhoService.adicionar(dto);
		return ResponseEntity.ok(vinho);
	}
	
	@GetMapping
	public ResponseEntity<List<VinhoResponseDTO>>listarVinhos()
	{
		List<VinhoResponseDTO> vinhos = vinhoService.listar();
		return ResponseEntity.ok(vinhos);
	}
	
	@GetMapping("/pais/{pais}")
	public ResponseEntity<List<VinhoResponseDTO>>listarVinhosPorPais(@PathVariable String pais)
	{
		List<VinhoResponseDTO> vinhos = vinhoService.listarPorPais(pais);
		return ResponseEntity.ok(vinhos);
	}
	
	@GetMapping("/preco")
	public ResponseEntity<List<VinhoResponseDTO>>listarVinhosPorPreco(@RequestParam (required = false) Double precoMinimo, @RequestParam (required = false) Double precoMaximo)
	{
		List<VinhoResponseDTO> vinhos = vinhoService.listarPorPreco(precoMinimo, precoMaximo);
		return ResponseEntity.ok(vinhos);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<VinhoResponseDTO>listarVinhosPorId(@PathVariable Long id)
	{
		VinhoResponseDTO vinho = vinhoService.listarPorId(id);
		return ResponseEntity.ok(vinho);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String>deletarVinho(@PathVariable Long id)
	{
		vinhoService.remover(id);
		return ResponseEntity.ok("Vinho deletado com sucesso");
	}
	@PutMapping("/{id}")
	public ResponseEntity<VinhoResponseDTO>atualizarVinho(@PathVariable Long id, @RequestBody VinhoRequestDTO dto)
	{
		VinhoResponseDTO vinhoAtualizado = vinhoService.atualizar(id, dto);
		return ResponseEntity.ok(vinhoAtualizado);
	}
}
