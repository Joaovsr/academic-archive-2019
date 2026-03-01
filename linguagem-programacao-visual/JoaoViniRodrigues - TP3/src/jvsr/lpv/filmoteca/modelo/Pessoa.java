package jvsr.lpv.filmoteca.modelo;

public class Pessoa implements Comparable<Pessoa> {
	
	String nome; 
	String profissao;
	
	public Pessoa(String nome, String profissao) {
		super();
		this.nome = nome;
		this.profissao = profissao;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getProfissao() {
		return profissao;
	}
	public void setProfissao(String profissao) {
		this.profissao = profissao;
	}
	
	@Override
	public String toString() {
		return String.format("Pessoa [nome=%s, profissao=%s]", nome, profissao);
	}
	
	
	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Pessoa)
			return nome.equalsIgnoreCase( ((Pessoa) obj).nome );
		else 
			return false;
	}
	
	@Override
	public int compareTo(Pessoa pessoa) {
		return nome.compareToIgnoreCase(pessoa.nome);
	}
	
}
