package jvr.ex2;

import java.util.List;

public abstract class Estoque { 
	 protected List<Produto> estoque;    
	 
	// Acrescenta um produto no estoque.  
	 public abstract void adicionar(Produto p);  
	 
	/* Obtém um produto do estoque segundo o nome do produto. Retorna null se o produto não estiver 
	cadastrado no estoque. */ 
	 public abstract Produto consultar(String nome);  
	 
	// Fornece o número de produtos armazenados no estoque. 
	 public abstract int tamanho(); 
	 
	// Obtém a relação de todos os produtos do estoque.  
	 public abstract Produto[] relatorio();  
}
