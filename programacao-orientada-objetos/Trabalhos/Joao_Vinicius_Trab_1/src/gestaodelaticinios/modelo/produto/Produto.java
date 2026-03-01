package gestaodelaticinios.modelo.produto;

public abstract class Produto { 
  private static int geraCodigo;   
  
  public abstract String getNome();
  
  public abstract void setNome(String nome);
  
  public abstract String getTipo();
  
  public abstract void setTipo(String tipo);
  
  public abstract String getDataProduto();
  
  public abstract float getQuantidade();
  
  public abstract void setQuantidade(float quantidade);

  public abstract float getPreco();
  
  public abstract void setPreco(float preco);

  public abstract int getCodigo();
  
  public abstract void setCodigo();
  
  public abstract String[] getOpcoes();
  
  public abstract String getTipoDeMedida();
  
  @Override
  public String toString() {
	return "Produto";
  }
  
  public static int gerarCodigo() {
	return geraCodigo++;
  }
} // class Produto
