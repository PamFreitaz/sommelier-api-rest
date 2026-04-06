package com.vinho.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Vinho {
	
	@Id //marca esse campo como chave primária da tabela
    // @GeneratedValue — o banco gera o id automaticamente e IDENTITY usa o autoincrement
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;
	
	private String nome;
	private String uva;
    private String pais;
    private String regiao;
    private Integer anoFabricacao;
    private Double preco;
    private Integer quantidade;
    private String observacoes;
    
    @ManyToOne //MANY = muitos vinhos e ONE = pertencem a UMA categoria
    @JoinColumn (name = "categoria_id") //define o nome da coluna a ser criada no banco
    private Categoria categoria;
    
    
	public Vinho() {
		
	}

	public Vinho(String nome, String uva, String pais, String regiao, Integer anoFabricacao, Double preco,
			Integer quantidade, String observacoes) {
		this.nome = nome;
		this.uva = uva;
		this.pais = pais;
		this.regiao = regiao;
		this.anoFabricacao = anoFabricacao;
		this.preco = preco;
		this.quantidade = quantidade;
		this.observacoes = observacoes;
	}

	public Long getId() {
		return id;
	}


	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getUva() {
		return uva;
	}

	public void setUva(String uva) {
		this.uva = uva;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public String getRegiao() {
		return regiao;
	}

	public void setRegiao(String regiao) {
		this.regiao = regiao;
	}

	public Integer getAnoFabricacao() {
		return anoFabricacao;
	}

	public void setAnoFabricacao(Integer anoFabricacao) {
		this.anoFabricacao = anoFabricacao;
	}

	public Double getPreco() {
		return preco;
	}

	public void setPreco(Double preco) {
		this.preco = preco;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

	public String getObservacoes() {
		return observacoes;
	}

	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}
	
	
	public Categoria getCategoria() {
		return categoria;
	}
	
    public void setCategoria(Categoria categoria) {
    	this.categoria = categoria;
    }	
}
