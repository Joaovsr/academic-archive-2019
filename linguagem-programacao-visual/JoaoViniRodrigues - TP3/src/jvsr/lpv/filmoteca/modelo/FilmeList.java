package jvsr.lpv.filmoteca.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class FilmeList {
	List<Filme> filmeList;
	
	public FilmeList() {
		filmeList = new ArrayList<>();
	}
	
	public boolean adicionar(Filme filme) {
		return filmeList.add(filme);
	}
	
	public boolean adicionar(List<Filme> filmes) {
		for(Filme f : filmes)
			filmeList.add(f);
		
		return true;
	}
	
	public boolean remover(Filme filme) {
		return filmeList.remove(filme);
	}
	
	public boolean atualizar(Filme filme) {
		int posicao = filmeList.indexOf(filme);
		if(posicao >=0) {
			filmeList.set(posicao, filme);
			return true;
		}
		return false;
	}
	
	public Filme pesquisar(Filme filme) {
		return filmeList.contains(filme) ? filme : null;
	}
	
	public Filme pesquisar(String titulo) {
		for(Filme filme : filmeList) 
			if(titulo.equalsIgnoreCase(filme.getTitulo()))
				return filme;
		
		return null;
	}

	@Override
	public String toString() {
		StringBuilder filmeListString = new StringBuilder();
		for(Filme f : filmeList)
			filmeListString.append(String.format("%s\n", f.toString()));
		
		return String.format("Filmes:\n%s", filmeListString.toString());
	}
	
	public int tamanho() {
		return filmeList.size();
	}
	/**
	 * @param termo_pesquisado, pode ser um título, nome de artista, autor ou diretor 
	 * @return retorna uma lista de id de filmes que contém o termo_pesquisado
	 */
	public List<Filme> pesquisarFilmes(String termo_pesquisado) {
		
		List<Filme> filmes = new ArrayList<>();
		
		for(Filme f : filmeList) {
			if(f.getTitulo().toLowerCase().contains(termo_pesquisado.toLowerCase())) {
				filmes.add(f);
				continue;
			}else {
				for(Pessoa p : f.getPessoaList()) {
					if(p.getNome().toLowerCase().contains(termo_pesquisado.toLowerCase())) {
						filmes.add(f);
						break;
					}
				}
			}
		}
		
		return filmes;
	}
	public List<Filme> obterFilmesOrdenadoPorAvaliacaoIMDB(){
		List<Filme> filmes = filmeList;
		Collections.sort(filmes, new Comparator<Filme>() {

			@Override
			public int compare(Filme f1, Filme f2) {
				float x = f1.getAvaliacao_imdb();
				float y = f2.getAvaliacao_imdb();
				return (x < y) ? -1 : ((x == y) ? 0 : 1);
			}
			
		}.reversed());
		return filmes;
	}
	
	public List<Filme> obterFilmesOrdenadoPorAvaliacaoPessoal(){
		List<Filme> filmes = filmeList;
		Collections.sort(filmes, new Comparator<Filme>() {

			@Override
			public int compare(Filme f1, Filme f2) {
				float x = f1.getAvaliacao_pessoal();
				float y = f2.getAvaliacao_pessoal();
				return (x < y) ? -1 : ((x == y) ? 0 : 1);
			}
			
		}.reversed());
		return filmes;
	}
}//class FilmeList
