package ti.too.cap10.excecao;

import java.util.Scanner;

public class LiberacaoAutomaticaDeRecurso {

	public static void main(String[] args) {
		liberacaoAutomaticaDeRecurso();
	}

	public static void liberacaoAutomaticaDeRecurso() {
		/* O try abaixo libera automaticamente o recurso criado, ou seja, não é necessário executar o método
		 * close sobre o objeto Scanner para liberar o recurso que permite ao programa ler do teclado. 
		 */
		try (Scanner scanner = new Scanner(System.in)) {
		
			System.out.printf("Valor: ");
			scanner.nextLine();
		} 
	}
} // class LiberacaoAutomaticaDeRecurso