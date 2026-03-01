package ti.poo.arquivo;

import static mos.es.EntradaESaida.exibirTexto;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class TestarArquivoTexto {
	private static ArquivoTexto arquivoTexto; 
	
	private TestarArquivoTexto() {
		testarArquivoTexto();
		System.exit(0);
	}

	public static void main(String[] args) {
		new TestarArquivoTexto();
	}

	public void testarArquivoTexto() {
		// Cria um objeto para acessar um arquivo texto.
		arquivoTexto = new ArquivoTexto();

		// Escreve as palavras abaixo no arquivo texto.
		escreverArquivo("água", "terra", "fogo", "ar", "amor");
		
		// Exibe o conteúdo do arquivo texto.
		lerArquivo("5 palavras");

		// Exclui a palavra fogo escrevendo  as palavras abaixo no arquivo texto.
		escreverArquivo("água", "terra", "ar", "amor");

		// Exibe o conteúdo atualizado do arquivo texto.
		lerArquivo("4 palavras após a exclusão de fogo");
		
		/* 
		 * Exclui todo o conteúdo do arquivo texto.
		 * 
		 * ATENÇÃO: Sempre que arquivo texto existir em disco, o seu conteúdo é apagado, esse é funcionamento padrão do método criar da classe ArquivoTexto. 
		 */
		escreverArquivo();
		
		// Exibe o arquivo texto vazio, uma vez que o seu conteúdo foi excluído.
		lerArquivo("arquivo vazio após a exclusão de todo o texto");
	}

	/**
	 * Teste de leitura do arquivo texto.
	 */
	public void lerArquivo(String titulo) {
		String nomeArquivo = String.format("arquivos%sPalavras.txt", File.separator);
		
		try { // Abre um arquivo texto.
			     arquivoTexto.abrir(nomeArquivo);

				 // Lê o conteúdo do arquivo.
				 String texto = arquivoTexto.ler();

				 // Formata o texto a ser exibido na barra de título da caixa de diálogo.
				 titulo = String.format("Arquivo %s - %s", nomeArquivo.substring(nomeArquivo.lastIndexOf('\\') + 1), titulo);
				 
				 // Exibe o conteúdo do arquivo.
				 exibirTexto(String.format("%s", texto), titulo, 10, 40);
				
				 // Fecha o arquivo.
			 	 arquivoTexto.fechar();
		} catch (FileNotFoundException e) { 
			System.err.println(String.format("Erro ao abrir o arquivo %s.", nomeArquivo));
		} catch (IOException e) { 
			System.err.println(String.format("Erro ao ler ou fechar o arquivo %s.", nomeArquivo));
		}
	} 
	
	/**
	 * Teste de escrita no arquivo texto. Escreve as strings do parâmetro texto no arquivo.
	 */
	public void escreverArquivo(String... texto) {
		String nomeArquivo = String.format("arquivos%sPalavras.txt", File.separator);
		
		try { // Cria um arquivo texto.
			    arquivoTexto.criar(nomeArquivo);
		
				// Escreve as strings no arquivo.
				for (String strings : texto) 
					arquivoTexto.escrever(strings);
				
				// Fecha o arquivo.
				arquivoTexto.fechar();
		} catch (FileNotFoundException e) { 
			System.err.println(String.format("Erro ao criar o arquivo %s.", nomeArquivo));
		} catch (IOException e) {
			System.err.println(String.format("Erro ao escrever ou fechar o arquivo %s.", nomeArquivo));
		}
	} 
} // class TestarArquivoTexto