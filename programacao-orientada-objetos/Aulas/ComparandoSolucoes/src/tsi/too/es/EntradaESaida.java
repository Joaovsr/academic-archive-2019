package tsi.too.es;

import static javax.swing.JOptionPane.*;

public class EntradaESaida {
	/**
	 * Exibe uma mensagem informativa em uma caixa de diálogo com o texto da barra de título definido em titulo.
	 */
	public static void msgInfo(String mensagem, String titulo) {
		showMessageDialog(null, mensagem, titulo, INFORMATION_MESSAGE);
	}
	
	/**
	 * Exibe um menu em uma caixa de diálogo para o usuário escolher uma das opções definidas no parâmetro opcoes.
	 * Retorna um inteiro indicando a opção escolhida pelo usuário ou JOptionPane.CLOSED_OPTION.
	 */
	public static int menu(String pergunta, String titulo, String[] opcoes) {
		return showOptionDialog(null, pergunta, titulo, DEFAULT_OPTION, QUESTION_MESSAGE, null, opcoes, opcoes[0]);
	}
	
	/**
	 * Lê uma string em uma caixa de diálogo com o texto da barra de título definido em titulo.
	 * Retorna a string lida ou null se o usuário cancelar a operação.
	 */
	public static String lerString(String mensagem, String titulo) {
		return showInputDialog(null, mensagem, titulo, QUESTION_MESSAGE);
	}
	
	/**
	 * Lê um número real em uma caixa de diálogo com o texto da barra de título definido em titulo.
	 * Retorna o numero lido ou null se o usuário cancelar a operação.
	 */
	public static Float lerNumeroReal(String mensagem, String titulo) {
		String valor = lerString(mensagem, titulo);
		
		return (valor != null) ? Float.parseFloat(valor) : null; 
	}
	
	/**
	 * Lê um número inteiro em uma caixa de diálogo com o texto da barra de título definido em titulo.
	 * Retorna o numero lido ou null se o usuário cancelar a operação.
	 */
	public static Integer lerNumeroInteiro(String mensagem, String titulo) {
		String valor = lerString(mensagem, titulo);
		
		return (valor != null) ? Integer.parseInt(valor) : null; 
	}
} // class EntradaESaida