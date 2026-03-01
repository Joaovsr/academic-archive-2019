package gestaodelaticinios.modelo.venda;

public class ItemDaVenda {
  public String descricao;
  public float quantidade, precoUnitario;
  
  public ItemDaVenda(String descricao, float quantidade, float precoUnitario) {
	this.descricao = descricao;
	this.quantidade = quantidade;
	this.precoUnitario = precoUnitario;
  }

  public String getDescricao() {
	return descricao;
  }

  public void setDescricao(String descricao) {
	this.descricao = descricao;
  }

  public float getQuantidade() {
	return quantidade;
  }

  public void setQuantidade(float quantidade) {
	this.quantidade = quantidade;
  }

  public float getPrecoUnitario() {
	return precoUnitario;
  }

  public void setPrecoUnitario(float precoUnitario) {
	this.precoUnitario = precoUnitario;
  }

  @Override
  public String toString() {
	return "ItemDaVenda [descricao=" + descricao + ", quantidade=" + quantidade + ", precoUnitario=" + precoUnitario
			+ "]";
  }
   
}
