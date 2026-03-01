package gestaodelaticinios.Dao;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Formatter;
import java.util.FormatterClosedException;
import java.util.Scanner;
/**
 * Fornece v�rios m�todos para manipular um arquivo texto em disco.
 * 
 * <blockquote>
 * <b>ATEN��O: </b>
 * Como o arquivo texto possui acesso sequencial somente uma opera��o pode ser realizada por vez: escrita ou leitura.
 * Se for leitura o arquivo deve ser aberto usando o m�todo <code>abrir</code>, se for escrita use o m�todo <code>criar</code>.
 * Ap�s o uso deve-se fechar o arquivo usando o m�todo <code>fechar</code>.
 * </blockquote>
 * 
 * @author Prof. M�rlon Oliveira da Silva
 * 
 * @version 0.2
 */
public class Arquivo {
	private Scanner inputScanner; // O conte�do do arquivo texto ser� lido usando um objeto Scanner.
	private FileInputStream fileInputStream; // Representa o arquivo texto como um arquivo de bytes. 
	private Formatter fileOutputFormatter; // O conte�do do arquivo texto ser� escrito usando um objeto Formatter.
	  
	/** 
	 * Abre um arquivo texto armazenado em disco somente para leitura. A escrita n�o � permitida.
	 * 
	 * @param nomeArquivo nome do arquivo a ser aberto.
	 * 
	 * @throws FileNotFoundException se o nome do arquivo n�o for encontrado.
	 */
	  public void abrir(String nomeArquivo) throws FileNotFoundException {
		  // Abre um arquivo de bytes para realizar a entrada de dados. 
		  fileInputStream = new FileInputStream(nomeArquivo);
		        
		  // O arquivo ser� lido como um arquivo de texto puro usando a classe java.util.Scanner. 
		  inputScanner = new Scanner(fileInputStream);
	  } 

	  /** 
	   * Cria um arquivo texto em disco. Se o arquivo j� existe o seu conte�do ser� apagado. O arquivo criado � s� para escrita. 
	   * 
	   * @param nomeArquivo nome do arquivo a ser criado.
	   * 
	   * @throws FileNotFoundException se o nome do arquivo n�o for encontrado.
	   */
	  public void criar(String nomeArquivo) throws FileNotFoundException {
		  // Cria um arquivo texto em disco.
		  fileOutputFormatter = new Formatter(nomeArquivo);
	  } 

	  /** 
	   * Escreve o <code>conteudo</code> no arquivo texto.
	   * 
	   * @param conteudo conte�do a ser escrito no arquivo texto.
	   * 
	   * @throws IOException ocorre se o arquivo estiver fechado.
	   */
	  public void escrever(String conteudo) throws IOException {
		  try {  // Escreve o conte�do no arquivo texto usando um objeto Formatter.
			       fileOutputFormatter.format("%s\n", conteudo);
		  } catch (FormatterClosedException e) {
			  throw new IOException();
		}
	  } 
	  
	  /** 
	   * L� o conte�do completo do arquivo texto.
	   * 
	   * As exce��es disparadas pelo m�todo <code>ler</code> tem o seu ponto de disparo nos m�todos <code>hasNextLine()</code> e <code>nextLine()</code> 
	   * da classe <code>java.util.Scanner</code>. Lembre que o arquivo texto � lido usando um objeto Scanner. Estas exce��es s�o geradas pelos m�todos dessa classe. 
	   * 
	   * @return um <code>String</code> com o conte�do lido do arquivo texto.
	   *
	   * @throws IOException ocorre se o arquivo estiver fechado.  
	   */
	  public String ler() throws IOException {
		  String conteudo = "";
		  
		  try { // L� o conte�do completo do arquivo.
			      while (inputScanner.hasNextLine()) 
			    	  conteudo += inputScanner.nextLine() + "\n";
		  
			      return conteudo;
		  } catch (Exception e) {
			  throw new IOException();
		}
	  } 
	  
	  /**
	   * Fecha os arquivos que foram criados para manipula��o do arquivo texto.
	   * 
	   * @throws IOException se ocorrer algum erro de E/S ao tentar fechar o arquivo.
	   */
	  public void fechar() throws IOException {
		  if (fileInputStream != null) fileInputStream.close();
		  if (inputScanner != null) inputScanner.close();
		  if (fileOutputFormatter != null) fileOutputFormatter.close();
	  } 
} // class ArquivoTexto