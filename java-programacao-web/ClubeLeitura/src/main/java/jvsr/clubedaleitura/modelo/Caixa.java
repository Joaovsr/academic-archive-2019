package jvsr.clubedaleitura.modelo;

public class Caixa {
	int idcaixa;
	String cor;
	
	public Caixa() {
		super();
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public int getIdcaixa() {
		return idcaixa;
	}
	public void setIdcaixa(int idcaixa) {
		this.idcaixa = idcaixa;
	}
	@Override
	public String toString() {
		return String.format("Caixa [idcaixa=%s, cor=%s]", idcaixa, cor);
	}
	
	
}
