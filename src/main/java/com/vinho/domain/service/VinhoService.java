package com.vinho.domain.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinho.application.dto.VinhoRequestDTO;
import com.vinho.application.dto.VinhoResponseDTO;
import com.vinho.domain.model.Categoria;
import com.vinho.domain.model.Vinho;
import com.vinho.domain.repository.CategoriaRepository;
import com.vinho.domain.repository.VinhoRepository;

@Service
public class VinhoService {

	@Autowired //Injetando as dependencias sozinho
	private VinhoRepository vinhoRepository;
	@Autowired
	private CategoriaRepository categoriaRepository;
	
	//Adicionar
	public VinhoResponseDTO adicionar(VinhoRequestDTO dto)
	{
		//instanciando (vinho) um objeto (Vinho)
		Vinho vinho = converterEntity(dto);
		
		// Lógica da Categoria:
	    // Verifica se o usuário enviou um ID de categoria no DTO
		if (dto.getCategoriaId() != null)
		{	// Busca a categoria no banco e se não existir o programa para e avisa o erro
			Categoria categoriaExistente = categoriaRepository.findById(dto.getCategoriaId()).orElseThrow(() -> new RuntimeException("Essa categoria não existe no banco!"));
			//Coloca a categoria encontrada dentro do objeto Vinho
			vinho.setCategoria(categoriaExistente);
		}
		//Salvando (persistindo) o vinho já novo com a categoria
		Vinho vinhoSalvo = vinhoRepository.save(vinho);
		
		//Transformando em resposta para o usuário
		return converterResponse(vinhoSalvo);
	}	
	
	//listar
	public List<VinhoResponseDTO> listar()
	{
		List<Vinho> listaVinhosEntity = vinhoRepository.findAll();
	    List<VinhoResponseDTO> listaVinhosDTO = new ArrayList<>(); // lista que vai receber os convertidos

	    for (Vinho vinho : listaVinhosEntity) {
	        VinhoResponseDTO dto = converterResponse(vinho); // converte
	        listaVinhosDTO.add(dto);                              // adiciona na lista
	    }

	    return listaVinhosDTO;
	}
	
	//listar por preço
	public List<VinhoResponseDTO> listarPorPreco(Double precoMinimo, Double precoMaximo)
	{
		if (precoMinimo == null)
	    {
	    	precoMinimo = 0.0;
	    }
		// Se o usuário não informou o máximo, usamos o limite máximo do Java
	    if (precoMaximo == null)
	    {
	    	precoMaximo = Double.MAX_VALUE;
	    }
	    
		List<Vinho> listaVinhosEntity = vinhoRepository.findByPrecoBetween(precoMinimo, precoMaximo);
	    List<VinhoResponseDTO> listaVinhosEncontrados = new ArrayList<>(); // lista que vai receber os convertidos
	    
	    for (Vinho vinho : listaVinhosEntity) {
	    		VinhoResponseDTO dto = converterResponse(vinho); // converte
	    		listaVinhosEncontrados.add(dto);                 // adiciona na lista
	    }

	    return listaVinhosEncontrados;
	}
	
	public List<VinhoResponseDTO> listarPorPais(String pais)
	{
		List<Vinho> listaVinhosEntity = vinhoRepository.findByPais(pais);
	    List<VinhoResponseDTO> listaVinhosDTO = new ArrayList<>(); // lista que vai receber os convertidos

	    for (Vinho vinho : listaVinhosEntity) {
	        VinhoResponseDTO dto = converterResponse(vinho); // converte
	        listaVinhosDTO.add(dto);                              // adiciona na lista
	    }

	    return listaVinhosDTO;
	}
	
	
	//listarPorId
	public VinhoResponseDTO listarPorId(Long id)
	{
		Vinho vinhoEntity = vinhoRepository.findById(id).orElseThrow(() -> new RuntimeException("Vinho não encontrado com id: " + id));
	    VinhoResponseDTO resultadoDTO = converterResponse(vinhoEntity);

	    return resultadoDTO;
	}
		
	//Atualizar
	public VinhoResponseDTO atualizar(Long id, VinhoRequestDTO dto)
	{
		Vinho vinhoExistente = vinhoRepository.findById(id).orElseThrow(() -> new RuntimeException("Vinho não encontrado"));
		
		//Só vai alterar se não for null
		if (dto.getNome() != null)
		{
			vinhoExistente.setNome(dto.getNome());
		}
		if (dto.getUva() != null)
		{
			vinhoExistente.setUva(dto.getUva());
		}
		if (dto.getPais() != null)
		{
			vinhoExistente.setPais(dto.getPais());
		}
		if (dto.getRegiao() != null)
		{
			vinhoExistente.setRegiao(dto.getRegiao());
		}
		if (dto.getAnoFabricacao() != null)
		{
			vinhoExistente.setAnoFabricacao(dto.getAnoFabricacao());
		}
		if (dto.getPreco() != null)
		{
			vinhoExistente.setPreco(dto.getPreco());
		}
		if (dto.getQuantidade() != null)
		{
			vinhoExistente.setQuantidade(dto.getQuantidade());
		}
		if (dto.getObservacoes() != null)
		{
			vinhoExistente.setObservacoes(dto.getObservacoes());
		}
		if (dto.getCategoriaId() != null)
		{
			Categoria novaCategoria = categoriaRepository.findById(dto.getCategoriaId())
					.orElseThrow(()-> new RuntimeException("Categoria não encontrada"));
			vinhoExistente.setCategoria(novaCategoria);		
		}
		//Salvando a entity que foi alterada no banco (persistência)
		vinhoRepository.save(vinhoExistente);
		//convertendo a entity de volta em dto para devolver a resposta ao front
		return converterResponse(vinhoExistente);
	}
	
	//Remover
	public void remover(Long id)
	{
		Vinho vinhoEntity = vinhoRepository.findById(id).orElseThrow(() -> new RuntimeException("Vinho não encontrado com id: " + id));
		vinhoRepository.delete(vinhoEntity);
	}
	
	
	//Estudar o mapper e como usar a ferramenta MapStruct que gera a conversão de entity e dto sozinha
	private Vinho converterEntity (VinhoRequestDTO dto)
	{
		Vinho vinhoEntity = new Vinho();
		
		
		vinhoEntity.setNome(dto.getNome());
		vinhoEntity.setAnoFabricacao(dto.getAnoFabricacao());
		vinhoEntity.setPais(dto.getPais());
		vinhoEntity.setUva(dto.getUva());
		vinhoEntity.setPreco(dto.getPreco());
		vinhoEntity.setRegiao(dto.getRegiao());
		vinhoEntity.setQuantidade(dto.getQuantidade());
		vinhoEntity.setObservacoes(dto.getObservacoes());
		return vinhoEntity;
	}
	
	private VinhoResponseDTO converterResponse (Vinho entity)
	{
		VinhoResponseDTO vinhoResponseDTO = new VinhoResponseDTO();
		
		vinhoResponseDTO.setId(entity.getId()); // só lendo o id que o banco gerou
		vinhoResponseDTO.setNome(entity.getNome());
		vinhoResponseDTO.setAnoFabricacao(entity.getAnoFabricacao());
		vinhoResponseDTO.setPais(entity.getPais());
		vinhoResponseDTO.setUva(entity.getUva());
		vinhoResponseDTO.setPreco(entity.getPreco());
		vinhoResponseDTO.setRegiao(entity.getRegiao());
		vinhoResponseDTO.setQuantidade(entity.getQuantidade());
		vinhoResponseDTO.setObservacoes(entity.getObservacoes());
		
		if (entity.getCategoria() != null) {
	        vinhoResponseDTO.setCategoriaNome(entity.getCategoria().getNome());
	    }
		
		return vinhoResponseDTO;
	}
}
