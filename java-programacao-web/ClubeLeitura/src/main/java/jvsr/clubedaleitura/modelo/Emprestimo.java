package jvsr.clubedaleitura.modelo;

public class Emprestimo {
	int idemprestimo, idamigo, idrevista;
	String dataEmprestimo, dataDevolucao;
	
	public Emprestimo() {
		super();
	}
	
	public int getIdemprestimo() {
		return idemprestimo;
	}
	public void setIdemprestimo(int idemprestimo) {
		this.idemprestimo = idemprestimo;
	}
	public int getIdamigo() {
		return idamigo;
	}
	public void setIdamigo(int idamigo) {
		this.idamigo = idamigo;
	}
	public int getIdrevista() {
		return idrevista;
	}
	public void setIdrevista(int idrevista) {
		this.idrevista = idrevista;
	}
	public String getDataEmprestimo() {
		return dataEmprestimo;
	}
	public void setDataEmprestimo(String dataEmprestimo) {
		this.dataEmprestimo = dataEmprestimo;
	}
	public String getDataDevolucao() {
		return dataDevolucao;
	}
	public void setDataDevolucao(String dataDevolucao) {
		this.dataDevolucao = dataDevolucao;
	}
	@Override
	public String toString() {
		return String.format(
				"Emprestimo [idemprestimo=%s, idamigo=%s, idrevista=%s, dataEmprestimo=%s, dataDevolucao=%s]",
				idemprestimo, idamigo, idrevista, dataEmprestimo, dataDevolucao);
	}
	
	
}
