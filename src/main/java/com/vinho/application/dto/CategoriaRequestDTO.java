package com.vinho.application.dto;

public class CategoriaRequestDTO {

	
	//informações que chegam do front, requisição
	private String nome;
	private String descricao;
	
	public CategoriaRequestDTO() {
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	
}
