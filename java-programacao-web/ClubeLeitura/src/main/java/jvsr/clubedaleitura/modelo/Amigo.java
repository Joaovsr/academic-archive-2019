package jvsr.clubedaleitura.modelo;

public class Amigo {
	int idamigo;
	String nome, telefone;
	
	public Amigo() {
		super();
	}
	public int getIdamigo() {
		return idamigo;
	}
	public void setIdamigo(int idamigo) {
		this.idamigo = idamigo;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	@Override
	public String toString() {
		return String.format("Amigo [idamigo=%s, nome=%s, telefone=%s]", idamigo, nome, telefone);
	}
}
