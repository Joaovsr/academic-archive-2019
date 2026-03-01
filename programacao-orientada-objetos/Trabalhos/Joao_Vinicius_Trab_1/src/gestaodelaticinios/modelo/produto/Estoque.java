package gestaodelaticinios.modelo.produto;

import static gestaodelaticinios.componentes.EntradaESaida.lerString;
import static gestaodelaticinios.componentes.EntradaESaida.msgAlerta;
import static gestaodelaticinios.componentes.EntradaESaida.msgErro;

import gestaodelaticinios.componentes.EntradaESaida;

public class Estoque {
  private Produto estoque[];
  private int quantidadeCadastrados;
  private final int CAPACIDADE;
  
  private static final int CAPACIDADE_PADRAO = 100;
  
  public Estoque() {
	this(CAPACIDADE_PADRAO);
  }
  
  public Estoque(int capacidade) {
	CAPACIDADE = capacidade;
	estoque = new Produto[CAPACIDADE];
  }

  public int getQuantidadeCadastrados() {
	return quantidadeCadastrados;
  }
  
  public int getCAPACIDADE() {
	return CAPACIDADE;
  }
  @Override
  public String toString() {
	return String.format("Estoque com %d produtos armazenados e com capacidade m�xima de armazenamento de %d produtos.", quantidadeCadastrados, CAPACIDADE);
  }
  
  public boolean adicionarProduto(Produto produto, String[] prompt, String titulo) {
	//valida se o estoque está lotado
	if (quantidadeCadastrados == CAPACIDADE) return false;
	
	//Ler dados do usuario.
	if(lerDadosProduto(produto, prompt, titulo)) {
	  this.estoque[quantidadeCadastrados++] = produto; 
	  return true; //produto cadastrado
	}else
	  return false; //Produto não cadastrado
  }
  
  public boolean adicionarProduto(Produto produto) {
	//valida se o estoque está lotado
	if (quantidadeCadastrados == CAPACIDADE) return false;
	this.estoque[quantidadeCadastrados++] = produto; 
	return true; //produto cadastrado
  }
  
  public static boolean lerDadosProduto(Produto produto, String[] prompt, String titulo) {
	int opcao; 
	Float quantidade = -1f;
	Float preco = -1f;
	//validando tipo e acrescentando tipo;
	opcao = EntradaESaida.menu(prompt[0], "Escolha o tipo: ", produto.getOpcoes());
	if (opcao != -1) produto.setTipo(produto.getOpcoes()[opcao]);
	else return false;
	  
	do {
	  String quantidadeTemp = lerString(prompt[1], "Forneça a Quantidade em "+ produto.getTipoDeMedida());
	  if (quantidadeTemp == null) 
		return false;
	  else 
		if (!quantidadeTemp.equals(""))
		  quantidade = Float.parseFloat(quantidadeTemp);
		
	  // Exibe mensagem de erro se quantidade negativa.
	  if (quantidade < 0) 
		msgErro("A quantidade do produto em estoque deve ser um número real positivo.", titulo);
	  else 
		produto.setQuantidade(quantidade);
	}while(quantidade < 0);
	  
	do {
	  String precoTemp = lerString(prompt[3], "Forneça o Preço em R$");
		
	  if (precoTemp == null) 
		return false;
	  else 
		if (!precoTemp.equals(""))
		  preco = Float.parseFloat(precoTemp);
		
	  // Exibe mensagem de erro se quantidade negativa.
	  if (preco < 0) 
		msgErro("A quantidade do produto em estoque deve ser um número real positivo.", titulo);
	  else 
		produto.setPreco(preco);
	}while(preco < 0);
	
	//MOSTRA DATA ATRIBUIDA AO PRODUTO
	msgAlerta(prompt[2], produto.getDataProduto());
	
	return true;
  }
  
  public void relatorio() {
	for (Produto produto : this.estoque) {
	  if (produto == null) return;
	  System.out.println(produto);
	}
  }
  
  public float getQuantidadeEmEstoque(String nome) {
	float quantidade =0;
	for (Produto produto : this.estoque) {
	  if (produto == null) break; 
	  if(produto.getNome().equals(nome)) {
		quantidade += produto.getQuantidade();
	  }
	  
	}
	return quantidade;
  }
  
  public float getQuantidadeEmEstoque(String nome, String data) {
	float quantidade =0;
	for (Produto produto : this.estoque) {
	  if (produto == null) break; 
	  if(produto.getNome().equals(nome)) {
		if (produto.getDataProduto().equalsIgnoreCase(EntradaESaida.getDataAtual()))
		  quantidade += produto.getQuantidade();
	  }
	  
	}
	return quantidade;
  }
  
  public void removeQuantidade( String nome, float quantidade) {
	for (Produto produto : this.estoque) {
	  if (produto == null) break; 
	  //Pega somente os tipos solicitados
	  if(produto.getNome().equals(nome)) {
		//removendo quantidade necessaria
		if (quantidade > produto.getQuantidade()) {
		  quantidade -= produto.getQuantidade();
		  produto = null;
		}else 
		  produto.setQuantidade(produto.getQuantidade() - quantidade);
	  }
	}
  }
}//Class EstoqueDeProdutos

