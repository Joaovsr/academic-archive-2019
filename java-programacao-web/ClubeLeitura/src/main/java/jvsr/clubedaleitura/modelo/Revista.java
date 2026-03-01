package jvsr.clubedaleitura.modelo;

public class Revista {
	int idrevista, idcaixa;
	String colecao, num_edicao, ano_revista;
	boolean disponibilidade;
	
	public Revista() {
		super();
	}
	public String getColecao() {
		return colecao;
	}
	public void setColecao(String colecao) {
		this.colecao = colecao;
	}
	public String getNum_edicao() {
		return num_edicao;
	}
	public void setNum_edicao(String num_edicao) {
		this.num_edicao = num_edicao;
	}
	public String getAno_revista() {
		return ano_revista;
	}
	public void setAno_revista(String ano_revista) {
		this.ano_revista = ano_revista;
	}
	public boolean isDisponibilidade() {
		return disponibilidade;
	}
	public void setDisponibilidade(boolean disponibilidade) {
		this.disponibilidade = disponibilidade;
	}
	public int getIdrevista() {
		return idrevista;
	}
	public int getIdcaixa() {
		return idcaixa;
	}
	public void setIdrevista(int idrevista) {
		this.idrevista = idrevista;
	}
	public void setIdcaixa(int idcaixa) {
		this.idcaixa = idcaixa;
	}
	@Override
	public String toString() {
		return String.format(
				"Revista [idrevista=%s, idcaixa=%s, colecao=%s, num_edicao=%s, ano_revista=%s, disponibilidade=%s]",
				idrevista, idcaixa, colecao, num_edicao, ano_revista, disponibilidade);
	}
	
}
