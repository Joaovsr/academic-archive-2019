package jvsr.lpv.filmoteca.modelo;

import java.util.ArrayList;
import java.util.List;

public class Filme implements Comparable<Filme> {
	private Long id;
	private List<Pessoa> pessoaList;
	private List<String> generoList;
	private String titulo;
	private String classificacao_indicativa;
	private String duracao;
	private String ano;
	private String data_lancamento;
	private String sinopse;
	private float avaliacao_imdb;
	private float avaliacao_pessoal;
	private boolean bluray, dvd;
	
	public Filme() {
		this.pessoaList = new ArrayList<Pessoa>();
		this.generoList = new ArrayList<String>();
		avaliacao_imdb = 0;
		avaliacao_pessoal = 0;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public List<Pessoa> getPessoaList() {
		return pessoaList;
	}
	public void setPessoaList(List<Pessoa> pessoaList) {
		this.pessoaList = pessoaList;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getClassificacao_indicativa() {
		return classificacao_indicativa;
	}
	public void setClassificacao_indicativa(String classificacao_indicativa) {
		this.classificacao_indicativa = classificacao_indicativa;
	}
	public String getDuracao() {
		return duracao;
	}
	public void setDuracao(String duracao) {
		this.duracao = duracao;
	}
	public String getAno() {
		return ano;
	}
	public void setAno(String ano) {
		this.ano = ano;
	}
	public String getData_lancamento() {
		return data_lancamento;
	}
	public void setData_lancamento(String data_lancamento) {
		this.data_lancamento = data_lancamento;
	}
	public String getSinopse() {
		return sinopse;
	}
	public void setSinopse(String sinopse) {
		this.sinopse = sinopse;
	}
	
	public List<String> getGeneroList() {
		return generoList;
	}

	public void setGeneroList(List<String> generoList) {
		this.generoList = generoList;
	}

	public float getAvaliacao_imdb() {
		return avaliacao_imdb;
	}

	public void setAvaliacao_imdb(float avaliacao_imdb) {
		this.avaliacao_imdb = avaliacao_imdb;
	}

	public float getAvaliacao_pessoal() {
		return avaliacao_pessoal;
	}

	public void setAvaliacao_pessoal(float avaliacao_pessoal) {
		this.avaliacao_pessoal = avaliacao_pessoal;
	}
	
	public boolean isBluray() {
		return bluray;
	}

	public void setBluray(boolean bluray) {
		this.bluray = bluray;
	}

	public boolean isDvd() {
		return dvd;
	}

	public void setDvd(boolean dvd) {
		this.dvd = dvd;
	}

	@Override
	public String toString() {
		StringBuilder pessoasString = new StringBuilder();
		for (Pessoa p : pessoaList) 
			pessoasString.append(String.format("%s[%s], ", p.getNome(), p.getProfissao()));
		
		StringBuilder generosString = new StringBuilder();
		for (String g : generoList)
			generosString.append(String.format("%s, ", g));
		
		return String.format(
				"Filme [id=%s, pessoas=%s, gêneros=%s, titulo=%s, classificacao_indicativa=%s, duracao=%s, ano=%s, data_lancamento=%s, sinopse=%s, avaliacao_imdb=%s, avaliacao_pessoal=%s, bluray=%s, dvd=%s]",
				id, pessoasString, generosString, titulo, classificacao_indicativa, duracao, ano, data_lancamento, sinopse,
				avaliacao_imdb, avaliacao_pessoal, bluray, dvd);
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Filme)
			return titulo.equals(((Filme) obj).titulo) ;
		else 
			return false;
	}
	
	@Override
	public int compareTo(Filme filme) {
		return titulo.compareTo(filme.titulo);
	}
	
}
