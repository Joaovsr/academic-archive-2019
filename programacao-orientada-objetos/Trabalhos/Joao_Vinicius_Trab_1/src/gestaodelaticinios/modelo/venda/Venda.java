package gestaodelaticinios.modelo.venda;

import java.util.ArrayList;

public class Venda {
	public int codigo;
	public String data, tipo, nomeCliente;
	public static int gerarCodigo;
	
	public ArrayList<ItemDaVenda>ItensDaVendaList;
	
	public Venda() {
	  ItensDaVendaList = new ArrayList<ItemDaVenda>();
	  codigo = ++gerarCodigo;
	}
	public Venda(String tipo, float quantidade, String Data) {
	  this();
	}
	
	public int getCodigo() {
		return codigo;
	}
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public String getNomeCliente() {
		return nomeCliente;
	}
	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}
	@Override
	public String toString() {
		return "Vendas [codigo=" + codigo + ", data=" + data + ", tipo=" + tipo + ", nomeCliente=" + nomeCliente
				+ ", Itens Da Venda=" + ItensDaVendaList + "]";
	}
	
	public void inserirItemDaVenda(ItemDaVenda ItemDaVenda) {
	  ItensDaVendaList.add(ItemDaVenda);
	}
	
	public ItemDaVenda[] obterItensDaVenda() {
	  return ItensDaVendaList.toArray(new ItemDaVenda[0]); 
	}
	
}
