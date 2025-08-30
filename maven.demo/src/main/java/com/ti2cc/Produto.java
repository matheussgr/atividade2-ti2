package com.ti2cc;

public class Produto {
	private int numero;
	private String nome;
	private float preco;
	private int quantidade;
	
	public Produto() {
	    this.numero = -1;        
	    this.nome = "";          
	    this.preco = 0.0f;       
	    this.quantidade = 0;     
	}
	
	public Produto(int numero, String nome, float preco, int quantidade) {
		this.numero = numero;
		this.nome = nome;
		this.preco = preco;
		this.quantidade = quantidade;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public float getPreco() {
		return preco;
	}

	public void setPreco(float preco) {
		this.preco = preco;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	@Override
	public String toString() {
		return "Produto [numero=" + numero + ", nome=" + nome + ", preco=" + preco + ", quantidade=" + quantidade + "]";
	}	
}