package jvr.ex2;

public class Produto { 
	 private String nome; // Nome do produto. 
	 private int quantidade; // Quantidade do produto armazenada em estoque. 
	 private double preco; // Preço unitário do produto. 
	 public Produto() { } 
	  
	 public Produto(String nome, int quantidade, double preco) { 
	  setNome(nome); 
	  setQuantidade(quantidade); 
	  setPreco(preco); 
	 } 
	 
	 public String getNome() { return nome; } 
	 public void setNome(String nome) { this.nome = nome; } 
	 
	 public int getQuantidade() { return quantidade; } 
	 public void setQuantidade(int quantidade) { this.quantidade = quantidade; } 
	 
	 public double getPreco() { return preco; } 
	 public void setPreco(double preco) { this.preco = preco; } 
}