package gestaodelaticinios.modelo.venda;

import java.util.ArrayList;

public class HistoricoVenda {
	
  private ArrayList<Venda>vendasList;
	
  public HistoricoVenda() {
	vendasList = new ArrayList<Venda>();
  }
  
  public void inserir(Venda venda) {
	vendasList.add(venda);
  }
  
  public Venda obter(int codigo) {
	for (Venda venda : vendasList)
	  if (codigo == venda.getCodigo())
		 return venda;
	return null;
  }
  
  public Venda[] historicoDeVendas() {
	return vendasList.toArray(new Venda[0]).clone();
  }
}
