package ti.poo.cap6.matriz;

public class Matriz {

	public static void main(String[] args) {
		matriz();
	}

	/**
	 * Apresenta o array bidimensional (matriz). 
	 */
	public static void matriz() {
		// Cria referências para uma matriz de números inteiros (int).
		int matriz4x4[][], matrizEscada[][];
		
		// Cria as 4 linhas e 4 colunas da matriz 4x4 de números inteiros.
		matriz4x4 = new int[4][4];
		
		// Cria e inicia uma matriz de objetos da classe String. 
		String[][] matriz3x2 = {{"sol", "lua"}, // Linha 0
											       {"mar", "terra"}, // Linha 1
											       {"água", "fogo"}}; // Linha 2
		
		// Cria as 5 linhas (1ª dimensão) da matriz escada de números inteiros.
		matrizEscada = new int[5][];
		
		/* 
		 * Cria as colunas (2ª dimensão) da matriz escada de números inteiros. Como o Java permite que cada linha da matriz tenha um 
		 * número de colunas diferente, a matriz escada terá um número crescente de colunas da linha 0 até a última linha.
		 */
		for (int linha = 0; linha < matrizEscada.length; linha++)
			matrizEscada[linha] = new int[linha + 1];
		
		// Preenche a matriz com números inteiros positivos, ímpares e sequenciais começando em 11. 
		preencherMatriz(matriz4x4, 11, 2);
		
		// Preenche a matriz com números inteiros negativos, pares e sequenciais começando com -100.
		preencherMatriz(matrizEscada, -100, -2);
		
		exibirMatriz("Matriz 4x4 de números inteiros\n", matriz4x4);
		exibirMatriz("\nMatriz escada de números inteiros\n", matrizEscada);
		exibirMatriz("\nMatriz 3x2 de strings\n", matriz3x2);
	} // matriz()
	
	/**
	 * Preenche a matriz com números inteiros sequenciais começando com valorInicial e incremento definido por passo. 
	 */
	public static void preencherMatriz(int[][] matriz, int valorInicial, int passo) {
		for (int linha = 0, valor = valorInicial; linha < matriz.length; linha++) 
			for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
				matriz[linha][coluna] = valor;
				valor += passo;
			}
	}
	
	/**
	 * Exibe uma mensagem e uma matriz de String no console. 
	 */
	public static void exibirMatriz(String mensagem, String[][] matriz) {
		System.out.print(mensagem);
		
		// Percorre as linhas da matriz, ou seja, a 1ª dimensão da matriz.
		for (String[] linha : matriz) {
			// Percorre as colunas de cada linha da matriz, ou seja, a 2ª dimensão da matriz.
			for (String string : linha)
				System.out.printf("%7s", string);
			
			// Avança o cursor no console para exibir a próxima linha da matriz. 
			System.out.println();
		}
	}

	/**
	 * Exibe uma mensagem e uma matriz de números inteiros no console. 
	 */
	public static void exibirMatriz(String mensagem, int[][] matriz) {
		System.out.print(mensagem);
		
		// Percorre as linhas da matriz, ou seja, a 1ª dimensão da matriz.
		for (int linha = 0; linha < matriz.length; linha++) {
			// Percorre as colunas de cada linha da matriz, ou seja, a 2ª dimensão da matriz.
			for (int coluna = 0; coluna < matriz[linha].length; coluna++)
				System.out.printf("%d  ", matriz[linha][coluna]);
			
			// Avança o cursor no console para exibir a próxima linha da matriz. 
			System.out.println();
		}
	}
} // class Matriz