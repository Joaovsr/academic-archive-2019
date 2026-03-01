package jvsr.lpv.filmoteca.utils;

public class FilmotecaArquivoTextoException extends Exception {
	public FilmotecaArquivoTextoException() {
		super("Formato do Arquivo Texto Filmoteca inválido");
	}

	public FilmotecaArquivoTextoException(String mensagem) {
		super(mensagem);
	}
}
