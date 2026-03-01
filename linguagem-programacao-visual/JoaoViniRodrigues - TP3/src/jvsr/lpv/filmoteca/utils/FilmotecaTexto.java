package jvsr.lpv.filmoteca.utils;

import java.util.ArrayList;
import java.util.List;

import jvsr.lpv.filmoteca.modelo.Filme;
import jvsr.lpv.filmoteca.modelo.FilmeList;
import jvsr.lpv.filmoteca.modelo.Pessoa;

public class FilmotecaTexto {
	//Identificadores texto
	private static final String ID_FILME_ARQUIVO = "##Filme",
			ID_GENERO_ARQUIVO = "gêneros=",
			ID_DIRETOR_ARQUIVO = "diretor=",
			ID_AUTORES_ARQUIVO = "autores=",
			ID_ELENCO_ARQUIVO = "elenco=",
			ID_SINOPSE_ARQUIVO = "sinopse=";
	
	public static String NOME_IMAGEM = "filme", EXTENSAO_IMAGEM = ".png";
	
	public static String AUTOR = "Autor", DIRETOR = "Diretor", ARTISTA = "Artista";
	public static String[] PROFISSOES = {AUTOR, DIRETOR, ARTISTA};
	
	//Obtém Filmes da String base 
	public static FilmeList obterListaDeFilmes(String texto, FilmeList filmeList) throws FilmotecaArquivoTextoException{
		texto.replaceAll("\r", "").replaceAll("\t", "").trim();

		//Valida o texto
		if (texto == null || texto.isBlank())
			throw new FilmotecaArquivoTextoException();

		int posicaoInicioFilme = 0, posicaoFinalFilme = 0;

		do{
			posicaoFinalFilme = texto.indexOf(ID_FILME_ARQUIVO, posicaoInicioFilme + ID_FILME_ARQUIVO.length());
			if(posicaoFinalFilme == -1) posicaoFinalFilme = texto.length();
			
			Filme filme;
			try {
				filme = obterFilme(texto.substring(posicaoInicioFilme, posicaoFinalFilme));
			}catch(Exception e) {
				throw new FilmotecaArquivoTextoException(
						String.format("Erro no Arquivo Texto\nLinha:%d-%d", 
								descobrirLinha(texto, posicaoInicioFilme),descobrirLinha(texto, posicaoFinalFilme)));
			}
			//Define a posição Inicial
			posicaoInicioFilme = posicaoFinalFilme;
			
			if(filmeList.pesquisar(filme) == null)
				filmeList.adicionar(filme);
			else
				filmeList.atualizar(filme);

		}while(texto.length() != posicaoFinalFilme);
		
		return filmeList;
	}
	
	//Obtém Filme da substring contendo somente os dados do filme
	private static Filme obterFilme(String texto) throws FilmotecaArquivoTextoException {
		int posicaoInicio = ID_FILME_ARQUIVO.length() + 1;
		int posicaoFinal = texto.indexOf('\n') ;
		Long id = Long.parseLong( texto.substring(posicaoInicio, posicaoFinal ).trim() );
		
		//Posiciona no ínicio 2ª linha
		posicaoInicio = texto.indexOf('\n') + 1;
		posicaoFinal = texto.indexOf(';', posicaoInicio);
		String titulo = texto.substring(posicaoInicio, posicaoFinal).trim();
		
		posicaoInicio = posicaoFinal + 1 ;
		posicaoFinal = texto.indexOf(';', posicaoInicio);
		String ano = texto.substring(posicaoInicio, posicaoFinal).trim();
		
		posicaoInicio = posicaoFinal + 1 ;
		posicaoFinal = texto.indexOf(';', posicaoInicio);
		String data_lancamento = texto.substring(posicaoInicio, posicaoFinal).trim();
		
		posicaoInicio = posicaoFinal + 1 ;
		posicaoFinal = texto.indexOf(';', posicaoInicio);
		String classificacao_indicativa = texto.substring(posicaoInicio, posicaoFinal).trim();
		try {
			int aux = Integer.parseInt(classificacao_indicativa);
			classificacao_indicativa = String.format("%d anos", aux);
		}catch(Exception e) { }
		
		posicaoInicio = posicaoFinal + 1 ;
		posicaoFinal = texto.indexOf(';', posicaoInicio);
		String duracao = texto.substring(posicaoInicio, posicaoFinal).trim();
		
		posicaoInicio = posicaoFinal + 1 ;
		posicaoFinal = texto.indexOf('\n', posicaoInicio);
		String avaliacao_IMDB_String = texto.substring(posicaoInicio, posicaoFinal).trim();
		float avaliacao_IMDB = Float.parseFloat(avaliacao_IMDB_String);
		
		posicaoInicio = texto.indexOf(ID_SINOPSE_ARQUIVO) + ID_SINOPSE_ARQUIVO.length(); //ínicio da linha sinopse, depois de sinopse=
		posicaoFinal = texto.indexOf(ID_GENERO_ARQUIVO); //inicio da linha genero=
		String sinopse = texto.substring(posicaoInicio, posicaoFinal).trim();
		
		posicaoInicio = posicaoFinal + ID_GENERO_ARQUIVO.length(); //inicio da linha genero= depois de genero=
		posicaoFinal = texto.indexOf(ID_DIRETOR_ARQUIVO); //inicio da linha diretor=
		List<String> generoList = obterGeneros(texto.substring(posicaoInicio, posicaoFinal));
		
		posicaoInicio = texto.indexOf(ID_DIRETOR_ARQUIVO); //inicio da linha diretor=
		posicaoFinal = texto.length();
		List<Pessoa> pessoaList = obterPessoas(texto.substring(posicaoInicio, posicaoFinal));
		
		Filme filme = new Filme();
		filme.setId(id);
		filme.setTitulo(titulo);
		filme.setAno(ano);
		filme.setData_lancamento(data_lancamento);
		filme.setClassificacao_indicativa(classificacao_indicativa);
		filme.setDuracao(duracao);
		filme.setAvaliacao_imdb(avaliacao_IMDB);
		filme.setSinopse(sinopse);
		filme.setGeneroList(generoList);
		filme.setPessoaList(pessoaList);
		
		return filme;
	}
	
	//Obtém generos da substring contendo somente generos
	private static List<String> obterGeneros(String texto){
		int posicaoInicio = 0, posicaoFinal;
		List<String> generoList = new ArrayList<String>();
		do {
			posicaoFinal = texto.indexOf(';', posicaoInicio);
			if(posicaoFinal == -1)
				posicaoFinal = texto.length();

			String genero = texto.substring(posicaoInicio, posicaoFinal).trim();

			posicaoInicio = posicaoFinal + 1 ;
			generoList.add(genero);
		}while(posicaoFinal != texto.length());
		return generoList;
	}
	
	//Obtém pessoas da substring contendo somente as pessoas[diretor, autor, artista]
	private static List<Pessoa> obterPessoas(String texto){
		List<Pessoa> pessoaList = new ArrayList<>();
		int posicaoInicio = texto.indexOf(ID_DIRETOR_ARQUIVO)+ID_DIRETOR_ARQUIVO.length(); 
		int posicaoFinal = texto.indexOf(ID_AUTORES_ARQUIVO);
		
		String texto_diretor = texto.substring(posicaoInicio, posicaoFinal);

		posicaoInicio = 0;
		do {
			posicaoFinal = texto_diretor.indexOf(';', posicaoInicio);
			if(posicaoFinal == -1)
				posicaoFinal = texto_diretor.length();

			String nome = texto_diretor.substring(posicaoInicio, posicaoFinal).trim();
			
			posicaoInicio = posicaoFinal + 1 ;
			
			pessoaList.add(new Pessoa(nome, DIRETOR));
		}while(posicaoFinal != texto_diretor.length());
		
		
		posicaoInicio = texto.indexOf(ID_AUTORES_ARQUIVO)+ID_AUTORES_ARQUIVO.length(); 
		posicaoFinal = texto.indexOf(ID_ELENCO_ARQUIVO);
		String texto_autores = texto.substring(posicaoInicio, posicaoFinal);

		posicaoInicio = 0;
		do {
			posicaoFinal = texto_autores.indexOf(';', posicaoInicio);
			if(posicaoFinal == -1)
				posicaoFinal = texto_autores.length();

			String nome = texto_autores.substring(posicaoInicio, posicaoFinal).trim();
			posicaoInicio = posicaoFinal + 1 ;
			
			pessoaList.add(new Pessoa(nome, AUTOR));
		}while(posicaoFinal != texto_autores.length());
		
		posicaoInicio = texto.indexOf(ID_ELENCO_ARQUIVO)+ID_ELENCO_ARQUIVO.length(); 
		posicaoFinal = texto.indexOf('\n', posicaoInicio);
		String texto_elenco = texto.substring(posicaoInicio, posicaoFinal);

		posicaoInicio = 0;
		do {
			posicaoFinal = texto_elenco.indexOf(';', posicaoInicio);
			if(posicaoFinal == -1)
				posicaoFinal = texto_elenco.length();

			String nome = texto_elenco.substring(posicaoInicio, posicaoFinal).trim();
			posicaoInicio = posicaoFinal + 1 ;
			
			pessoaList.add(new Pessoa(nome, ARTISTA));
		}while(posicaoFinal != texto_elenco.length());
		
		return pessoaList;
	}
	
	public static int descobrirLinha(String texto, int posicao) {
		int p = 0;
		int linha = 0;
		
		do {
			linha++;
			p = texto.indexOf('\n', p) + 1;
		}while(p<posicao);
		
		return linha;
	}
}
