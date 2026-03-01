package gestaodelaticinios.componentes;

import static javax.swing.JOptionPane.*;
import static javax.swing.JOptionPane.showMessageDialog;

import java.awt.Dimension;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;

public class EntradaESaida {
  //Exibe menu com opções.
  public static int menu (String mensagem, String titulo, String[]opcoes) {
	return showOptionDialog(null, titulo, mensagem, DEFAULT_OPTION, QUESTION_MESSAGE, null, opcoes, opcoes[0]);
  }
  
  /* 
   * Exibe uma mensagem informativa em uma caixa de diálogo. 
   * O parâmetro titulo define o texto da barra de título da caixa de diálogo.
   */
  public static void msgInfo(String titulo, String mensagem) {
	showMessageDialog(null, mensagem, titulo, INFORMATION_MESSAGE);
  }
	
  /* 
   * Exibe um objeto em uma caixa de diálogo. 
   * O parâmetro titulo define o texto da barra de t�tulo da caixa  de diálogo.
   */
  public static void msgInfo(String titulo, Object objeto) {
	showMessageDialog(null, objeto, titulo, INFORMATION_MESSAGE);
  }
	
  /*
   * Exibe uma mensagem de erro em uma caixa de diálogo. 
   * O par�metro titulo define o texto da barra  de título da caixa de diálogo.
   */
  public static void msgErro(String titulo, String mensagem) {
	showMessageDialog(null, mensagem, titulo, ERROR_MESSAGE);
  }

  /* 
   * Exibe uma mensagem de alerta em uma caixa de diálogo. 
   * O par�metro titulo define o texto da barra de tátulo da caixa de diálogo.
   */
  public static void msgAlerta(String titulo, String mensagem) {
	showMessageDialog(null, mensagem, titulo, WARNING_MESSAGE);
  }
	
  /* 
   * Lê uma string em uma caixa de diálogo. 
   * Retorna a string lida ou null se o usuário cancelar a operação, ou seja, 
   * clicar no botão Cancelar ou Fechar da caixa de diálogo. 
   * O parâmetro título define o texto da barra de título da caixa de diálogo. 
   */
  public static String lerString(String titulo, String mensagem) {
	return showInputDialog(null, mensagem, titulo, INFORMATION_MESSAGE);
  }
  
  /* 
   * Método sobrecarregado com opcao de NÃO aceitar string vazia.
   * True aceita string vazia; False rejeita e pede novamente. 
   */
  public static String lerString(String titulo, String mensagem, boolean stringEmBranco) {
	String string;
	if (stringEmBranco == false) {
	  do {
	    string = showInputDialog(null, mensagem, titulo, INFORMATION_MESSAGE);
	  } while (string.isEmpty());
	  return string;
	}else
	  return showInputDialog(null, mensagem, titulo, INFORMATION_MESSAGE);
  }
  
  /* 
   * Lê um número em uma caixa de diálogo. 
   * Retorna a número lido ou null se o usuário cancelar a operação, ou seja, 
   * clicar no botão Cancelar ou Fechar da caixa de diálogo. 
   * O parâmetro título define o texto da barra de título da caixa de diálogo. 
   */
  public static Integer lerNumeroInteiro(String titulo, String mensagem) {
	// Lê o valor como string.
	String valor = lerString(titulo, mensagem);
		
	/* Se a opera��o n�o foi cancelada converte o valor para n�mero inteiro e 
	 * retorna o valor lido, caso contr�rio retorna null. */
	return (valor != null) ? Integer.parseInt(valor) : null;
  }
	
  /* 
   * Lê um número real em uma caixa de diálogo. 
   * Retorna o número lido ou null se o usuário cancelar a operação, 
   * ou seja, clicar no botão Cancelar ou Fechar da caixa de di�logo. 
   * O parâmetro titulo define o texto da barra de t�tulo da caixa de diálogo. 
   */
  public static Float lerNumeroReal(String titulo, String mensagem) {
	// L� o valor como string.
	String valor = lerString(titulo, mensagem);
		
	/* Se a operação não foi cancelada converte o valor para número real 
	 * e retorna o valor lido, caso contrário retorna null.*/
	return (valor != null) ? Float.parseFloat(valor) : null;
  }
	
  /* 
   * Exibe o texto em uma caixa de diálogo usando uma área de texto. 
   * O parâmetro titulo define o texto da barra de título da caixa de diálogo.
   */
  public static void msgTexto(String titulo, String texto) {
	// Cria a área de texto com 10 linhas de texto e 40 colunas de caracteres em cada linha.
	JTextArea textArea = new JTextArea(10, 40);
		
	// Define a área de texto como não editável.
	textArea.setEditable(false);
		
	// Define a quebra automática das linha de texto.
	textArea.setLineWrap(true);
		
	// Define que a quebra automática das linha de texto ocorra entre palavras.
	textArea.setWrapStyleWord(true);

	// Escreve o texto na área de texto.
	textArea.setText(texto);
		
	// Cria um painel rolável (JScrollPane) para exibir a área de texto.
	JScrollPane scrollPane = new JScrollPane(textArea);
		
	// Exibe a �rea de texto (encapsulada no painel rol�vel) na caixa de di�logo.
	msgInfo(titulo, scrollPane);
  } 

  /*
   *   Exibe uma tabela em uma caixa de di�logo. Os par�metros s�o:
   * 
   *   titulo:  texto da barra de t�tulo da caixa de di�logo;
   *   dados: conte�do das linhas e colunas da tabela;
   *   colunas: nomes das colunas da tabela;
   *   largura: largura em pixels da tabela;
   *   altura: altura em pixels da tabela. 
   */
	public static void exibirTabela(String titulo, Object[][] dados, String[] colunas, int largura, int altura) {
		// Cria uma tabela com os dados e nomes de colunas a serem exibidos na tabela.
		JTable table = new JTable(dados, colunas);
		
		// Define o tamanho (largura e altura) da �rea de visualiza��o da tabela.
		table.setPreferredScrollableViewportSize(new Dimension(largura, altura));
		
		// Cria um painel rol�vel (JScrollPane) para exibir a tabela.
		JScrollPane scrollPane = new JScrollPane(table);
				
		// Exibe a tabela (encapsulada no painel rol�vel) na caixa de di�logo.
		msgInfo(titulo, scrollPane);
	} 
	
	  public static String getDataAtual() {
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		return formatter.format(date);
	  }
	  
	  public static String getDataAtualComHoras() {
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		return formatter.format(date);
	  }
} // class EntradaESaida