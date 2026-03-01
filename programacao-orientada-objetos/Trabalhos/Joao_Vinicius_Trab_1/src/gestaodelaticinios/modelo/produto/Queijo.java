package gestaodelaticinios.modelo.produto;

import static gestaodelaticinios.componentes.EntradaESaida.getDataAtual;

public class Queijo extends Produto {
	
  protected String nome;
  protected String tipo;
  protected float quantidade;
  protected String dataFabricacao;
  protected float preco;
  protected int codigo;
  
  public final static float LEITE_NECESSARIO_PARA_FABRICACAO = 10;
  public final String TIPO_DE_MEDIDA = "KG";
  public final static String opcoes[] = {"Muçarela/Mozarela", "Minas Padrão", "Parmesão", "Prato", "Frescal"};
  
  public Queijo () {
	//chama metodo sobrecarregado para inicializar variavéis.
	this("", 0, getDataAtual(), 0 );
  }
  
  public Queijo (String tipo, float quantidade, String dataFabricacao, float preco) {
	this.nome = "Queijo";
	this.tipo = tipo;
	this.quantidade = quantidade;
	this.dataFabricacao = dataFabricacao;
	this.preco = preco;
	this.codigo = Produto.gerarCodigo();
  }
  
  public String getNome() {
	return this.nome;
  }

  public void setNome(String nome) {
	this.nome = nome;
  }
  
  public String getTipo() {
	return tipo;
  }
  public void setTipo(String tipo) {
	this.tipo = tipo;
  }
  
  public float getQuantidade() {
	return quantidade;
  }
  public void setQuantidade(float quantidade) {
	this.quantidade = quantidade;
  }
  
  public String getDataProduto() {
	return dataFabricacao;
  }
  public void setDataProduto(String dataFabricacao) {
	this.dataFabricacao = dataFabricacao;
  }
  
  public float getPreco() {
	return preco;
  }
  
  public void setPreco(float preco) {
	this.preco = preco;
  }
  
  public int getCodigo() {
	return codigo;
  }
  
  public void setCodigo() {
	this.codigo = gerarCodigo();
  }
  
  @Override
  public String toString() {
	return "Queijo [tipo=" + tipo + ", quantidade=" + quantidade + TIPO_DE_MEDIDA+ ", dataFabricação="
			+ dataFabricacao + ", preco=" + preco + ", codigo=" + codigo + "]";
  }
  
  public String[] getOpcoes() {
	return opcoes;
  }

  public String getTipoDeMedida() {
	return TIPO_DE_MEDIDA;
  }

}
