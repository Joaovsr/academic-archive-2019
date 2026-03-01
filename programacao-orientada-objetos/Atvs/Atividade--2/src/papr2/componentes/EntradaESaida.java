package papr2.componentes;

import static javax.swing.JOptionPane.*;
import static javax.swing.JOptionPane.showMessageDialog;

import java.awt.Dimension;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;

public class EntradaESaida {
	
	public static int menu (String mensagem, String titulo, String[]opcoes) {
	  return showOptionDialog(null, titulo, mensagem, DEFAULT_OPTION, QUESTION_MESSAGE, null, opcoes, opcoes[0]);
	}
	/**
	 * Exibe uma mensagem informativa em uma caixa de di�logo. O par�metro titulo define o texto da barra de t�tulo da caixa de di�logo. 
	 */
	public static void msgInfo(String titulo, String mensagem) {
		showMessageDialog(null, mensagem, titulo, INFORMATION_MESSAGE);
	}
	
	/**
	 * Exibe um objeto em uma caixa de di�logo. O par�metro titulo define o texto da barra de t�tulo da caixa  de di�logo. 
	 */
	public static void msgInfo(String titulo, Object objeto) {
		showMessageDialog(null, objeto, titulo, INFORMATION_MESSAGE);
	}
	
	/**
	 * Exibe uma mensagem de erro em uma caixa de di�logo. O par�metro titulo define o texto da barra  de t�tulo da caixa de di�logo. 
	 */
	public static void msgErro(String titulo, String mensagem) {
		showMessageDialog(null, mensagem, titulo, ERROR_MESSAGE);
	}

	/**
	 * Exibe uma mensagem de alerta em uma caixa de di�logo. O par�metro titulo define o texto da barra de t�tulo da caixa de di�logo. 
	 */
	public static void msgAlerta(String titulo, String mensagem) {
		showMessageDialog(null, mensagem, titulo, WARNING_MESSAGE);
	}
	
	/**
	 * L� uma string em uma caixa de di�logo. Retorna a string lida ou null se o usu�rio cancelar a opera��o, ou seja, clicar no bot�o Cancelar ou Fechar da caixa de di�logo. 
	 * O par�metro titulo define o texto da barra de t�tulo da caixa de di�logo. 
	 */
	public static String lerString(String titulo, String mensagem) {
		return showInputDialog(null, mensagem, titulo, INFORMATION_MESSAGE);
	}
	
	/**
	 * L� um n�mero inteiro em uma caixa de di�logo. Retorna o n�mero lido ou null se o usu�rio cancelar a * opera��o, ou seja, clicar no bot�o Cancelar ou Fechar da caixa de di�logo. 
	 * O par�metro titulo define o texto da barra de t�tulo da caixa de di�logo. 
	 */
	public static Integer lerNumeroInteiro(String titulo, String mensagem) {
		// L� o valor como string.
		String valor = lerString(titulo, mensagem);
		
		// Se a opera��o n�o foi cancelada converte o valor para n�mero inteiro e retorna o valor lido, caso contr�rio retorna null.
		return (valor != null) ? Integer.parseInt(valor) : null;
	}
	
	/**
	 * L� um n�mero real em uma caixa de di�logo. Retorna o n�mero lido ou null se o usu�rio cancelar a opera��o, ou seja, clicar no bot�o Cancelar ou Fechar da caixa de di�logo. 
	 * O par�metro titulo define o texto da barra de t�tulo da caixa de di�logo. 
	 */
	public static Float lerNumeroReal(String titulo, String mensagem) {
		// L� o valor como string.
		String valor = lerString(titulo, mensagem);
		
		// Se a opera��o n�o foi cancelada converte o valor para n�mero real e retorna o valor lido, caso contr�rio retorna null.
		return (valor != null) ? Float.parseFloat(valor) : null;
	}
	
	/**
	 * Exibe o texto em uma caixa de di�logo usando uma �rea de texto. O par�metro titulo define o texto da barra de t�tulo da caixa de di�logo.
	 */
	public static void msgTexto(String titulo, String texto) {
		// Cria a �rea de texto com 10 linhas de texto e 40 colunas de caracteres em cada linha.
		JTextArea textArea = new JTextArea(10, 40);
		
		// Define a �rea de texto como n�o edit�vel.
		textArea.setEditable(false);
		
		// Define a quebra autom�tica das linha de texto.
		textArea.setLineWrap(true);
		
		// Define que a quebra autom�tica das linha de texto ocorra entre palavras.
		textArea.setWrapStyleWord(true);

		// Escreve o texto na �rea de texto.
		textArea.setText(texto);
		
		// Cria um painel rol�vel (JScrollPane) para exibir a �rea de texto.
		JScrollPane scrollPane = new JScrollPane(textArea);
		
		// Exibe a �rea de texto (encapsulada no painel rol�vel) na caixa de di�logo.
		msgInfo(titulo, scrollPane);
	} 

	/**
	 * Exibe uma tabela em uma caixa de di�logo. Os par�metros s�o:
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
} // class EntradaESaida