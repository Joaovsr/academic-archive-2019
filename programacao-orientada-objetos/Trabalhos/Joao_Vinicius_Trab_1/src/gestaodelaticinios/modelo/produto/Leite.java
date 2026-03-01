package gestaodelaticinios.modelo.produto;

import static gestaodelaticinios.componentes.EntradaESaida.getDataAtual;

public class Leite extends Produto {
  
  protected String nome;
  protected String tipo;
  protected float quantidade;
  protected String dataRecebimento;
  protected float preco;
  protected int codigo;

  public final String TIPO_DE_MEDIDA = "Litros";
  public final String[] opcoes = {"Fresco", "Gelado"};
  
  public Leite () {
	//chama metodo sobrecarregado para inicializar variavéis.
	this("", 0, getDataAtual(), 0);
  }
  
  public Leite (String tipo, float quantidade, String dataRecebimento, float preco) {
	this.nome = "Leite";
	this.tipo = tipo;
	this.quantidade = quantidade;
	this.dataRecebimento = dataRecebimento;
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
	return dataRecebimento;
  }
  public void setDataProduto(String dataRecebimento) {
	this.dataRecebimento = dataRecebimento;
  }
  
  public float getPreco() {
	return preco;
  }
  
  public void setPreco(float preco) {
	this.preco = preco;
  }
  
  @Override
  public int getCodigo() {
	return codigo;
  }
  
  public void setCodigo() {
	this.codigo = gerarCodigo();
  }
  
  @Override
  public String toString() {
	return "Leite [tipo=" + tipo + ", quantidade=" + quantidade + TIPO_DE_MEDIDA + ", dataRecebimento="
			+ dataRecebimento + ", preco=" + preco + ", codigo=" + codigo + "]";
  }

  public String[] getOpcoes() {
	return opcoes;
  }

  public String getTipoDeMedida() {
	return TIPO_DE_MEDIDA;
  }


  
}
