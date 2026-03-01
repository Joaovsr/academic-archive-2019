package ti.too.cap10.excecao;

import static javax.swing.JOptionPane.CLOSED_OPTION;
import static javax.swing.SwingConstants.CENTER;

import static mos.es.EntradaESaida.exibirTabela;
import static mos.es.EntradaESaida.lerNumeroReal;
import static mos.es.EntradaESaida.menu;
import static mos.es.EntradaESaida.msgAlerta;
import static mos.es.EntradaESaida.msgErro;
import static mos.es.EntradaESaida.msgInfo;

import mos.es.EntradaESaida;

public class TratamentoDeExcecao {

	public static void main(String[] args) {
		tratamentoDeExcecao();
	}

	private static void tratamentoDeExcecao() {
		String opcoes[] = {"Divisão Inteira", "Raiz Quadrada", "Pilha de Métodos"};
		int opcao;
		
		try {	do { 
					opcao = menu("Escolha uma opção.", "Tratamento de Exceções", opcoes);

					switch (opcao) {
					case 0: divisaoInteira(); break;
					case 1: raizQuadrada(); break;
					case 2: pilhaDeMetodos(); break;
					}
			  	} while (opcao != CLOSED_OPTION);
			} catch (Exception exception) {
				msgErro("Um erro ocorreu e o programa será finalizado.\nFavor contactar a Equipe de TI.", "Tratamento de Exceções");
			} finally { 
				// Os recursos consumidos pelo programa devem ser liberados no bloco finally se uma exceção ocorrer e o programa não puder continuar. 
				System.out.println("Tchau...");
				System.exit(0);
			}
	}

	private static void pilhaDeMetodos() {
		msgInfo("O programa cochilará por 2 segundos quando esta janela for fechada.", "Pilha de Métodos");
		
		try { metodo1();
		} catch (Exception exception) {
			msgAlerta("O cochilo foi interrompido.", "Pilha de Métodos");
			
			//  Exibe no console a pilha de chamada de métodos em execução (stack trace).
			exception.printStackTrace();
			
			// Obtém as informações sobre a pilha de chamada de métodos em execução.
			StackTraceElement stackTraceElement[] = exception.getStackTrace();
			
			// Exibe  as informações sobre a pilha de chamada de métodos em execução em uma tabela.
			msgStackTrace(stackTraceElement);
		}
	}
	
	/**
	 * Exibe as informações da pilha de chamada de métodos em execução (stack trace) em uma tabela.
	 */
	private static void msgStackTrace(StackTraceElement[] stackTraceElement) {
		// Cria os nomes das colunas da tabela.
		String colunas[] = {"Arquivo", "Classe", "Método", "Linha"};
		
		// Cria a tabela.
		String  tabela[][] = new String[stackTraceElement.length][colunas.length];
		
		// Obtém o nome do arquivo, da classe, do método e o número da linha.
		int lin = 0;
		for (StackTraceElement element : stackTraceElement) {
			tabela[lin][0] = element.getFileName();
			tabela[lin][1] = element.getClassName();
			tabela[lin][2] = element.getMethodName();
			tabela[lin++][3] = Integer.toString(element.getLineNumber());
		}
		// Define o alinhamento e a largura das colunas da tabela.
		int[] alinhamentoColunas = {CENTER, CENTER, CENTER, CENTER}, larguraColunas = {170, 260, 140, 55}; 
		
		exibirTabela("Pilha de Métodos", tabela, colunas, larguraColunas, alinhamentoColunas, 630, 64);
	}

	private static void metodo1() throws Exception {
		try { metodo2();
		} catch (Exception exception) {
			throw new Exception("Exceção disparada no metodo1.", exception);
		}
	}
	
	private static void metodo2() throws Exception {
		try { metodo3();
		} catch (Exception exception) {
			throw new Exception("Exceção disparada no metodo2.", exception);
		}
	}
	
	private static void metodo3() throws Exception {
		// Provoca uma pausa no programa de 2 segundos.
		try { pausa(2); 
		} catch (InterruptedException exception) {
			throw new Exception("Exceção disparada no metodo3.", exception);
		}
	}

	/**
	 * Gera uma pausa na execução do programa de acordo com o tempo (segundos) defiinido. 
	 */
	private static void pausa(int tempo) throws InterruptedException {
		Thread.sleep(tempo * 1000);
		
		// Dispara a exceção InterruptedException.
		throw new InterruptedException("Exceção disparada no método pausa.");
	}

	/**
	 * Lê um número real, calcula a raiz quadrada e exibe o resultado.
	 */
	private static void raizQuadrada() {
		Float numero;
		
		// Finaliza quando o usuário clicar no botão Cancelar da caixa de diálogo.
		while (true) {
			try {  numero = lerNumeroReal("Número:", "Raiz Quadrada");
					  if (numero == null) return;
		
					  msgInfo(String.format("Raiz = %1.2f", calcularRaizQuadrada(numero)), "Raiz Quadrada");
					  
			} catch (RaizQuadradaException exception) {
					msgErro(String.format("%s\nNão é possível fazer esse cálculo com um número inteiro.", exception.getMessage()), "Raiz Quadrada");
			} catch (NumberFormatException exception) {
					msgErro("Você deve deve digitar um número positivo.", "Raiz Quadrada");
			}
		}
	}

	/**
	 * Calcula a raiz quadrada de um número real.
	 */
	private static double calcularRaizQuadrada(Float numero) throws RaizQuadradaException {
		if (numero < 0)
			throw new RaizQuadradaException(); // Dispara a exceção RaizQuadradaException.
		else
			return Math.sqrt(numero);
	}

	/**
	 * Dispara, detecta e trata a exceção divisão por zero, representada no Java pela classe java.lang.ArithmeticException.
	 */
	private static void divisaoInteira() {
		Integer dividendo, divisor;

		dividendo = lerNumeroInteiro("Dividendo:", "Divisão Inteira", "O dividendo deve ser um número inteiro.");
		if (dividendo == null) return;
					  
		divisor = lerNumeroInteiro("Divisor:", "Divisão Inteira",  "O divisor deve ser um número inteiro.");
		if (divisor == null) return;
		
		try { msgInfo(String.format("Quociente = %d", dividendo / divisor), "Divisão Inteira");
			} catch (ArithmeticException exception) {
				msgErro("Não é possível realizar a divisão por zero com números inteiros.\n", "Divisão Inteira");
			} 
	}
	
	/**
	 * Lê e valida o número inteiro.
	 * Retorna o número lido ou null se o usuário cancelar a operação de leitura.
	 */
	private static Integer lerNumeroInteiro(String mensagem, String titulo, String mensagemErro ) {
		while (true) 
			try {  Integer numero = EntradaESaida.lerNumeroInteiro(mensagem, titulo);
					  return (numero != null) ? numero : null;
					  
			} catch (NumberFormatException exception) {
				msgErro(mensagemErro, titulo);
			}
	}
} // class TratamentoDeExcecao
