package ti.poo.cap6.vetor;

import java.util.Arrays;

public class Vetor {

	public static void main(String[] args) {
		vetor();
	}

	/**
	 * Apresenta o array unidimensional (vetor). 
	 */
	public static void vetor() {
		int numeros[], // Cria uma referência para um vetor de números inteiros (int).
		         tamanho = 10; // Cria uma variável do tipo int.
		
		// Cria e inicia dois vetores de números inteiros.
		int[] impares = {1, 3, 5, 7, 9 }, pares = {0, 2, 4, 6, 8 };
		
		// Cria um vetor de 10 números inteiros.
		numeros = new int[tamanho];
		
		// Cria e inicia um vetor de 5 caracteres;
		char vogais[] = {'a', 'e', 'i', 'o', 'u'};
		
		// Cria e inicia um vetor de 2 números reais (double).
		double constantes[] = {Math.E, Math.PI};

		// Cria e inicia um vetor de objetos da classe Curso.
		Curso cursos[] = {new Curso("Matemática", 100), new Curso("Biologia", 45), new Curso("Inglês", 60), new Curso("Geografia", 70)};
		
		// Cria e inicia um vetor de objetos da classe String.
		String frutas[] = {"uva", "laranja", "abacaxi", "banana", "acerola"};

		// Cria e inicia um vetor de números reais (float).
		float numerosReais[] = {3.5f, 2.5f, 6.5f, 9.75f, 8.15f, 1.5f};
		
		// Exibe o vetor de números reais usando o método público estático toString da classe java.util.Arrays.
		System.out.printf("O números de Neper e Pi: %s\n\n", Arrays.toString(constantes));
		
		// Exibe o vetor de caracteres usando o método exibirVetor(String , char[]). 
		exibirVetor("Vogais: ", vogais);
		
		// Exibe os vetores de números inteiros usando o método sobrecarregado exibirVetor(String , int[]).
		exibirVetor("\n\nVetor de números pares: ", pares);
		exibirVetor("\n\nVetor de números ímpares: ", impares);
		exibirVetor("\n\nVetor de números inteiros: ", numeros);

		// Exibe os vetores de objetos usando o método sobrecarregado exibirVetor(String , Object[])
		exibirVetor("\n\n- Relação de Cursos\n", cursos);
		exibirVetor("\n- Relação de Frutas\n", frutas);

		// Exibe o vetor de objetos usando o método público estático toString da classe java.util.Arrays.
		System.out.printf("\nCursos: %s", Arrays.toString(cursos));

		// Preenche o vetor de números inteiros com números inteiros sequenciais  começando em 10.
		preencherVetor(numeros, 10);
		
		// Exibe os vetores de números inteiros usando o método sobrecarregado exibirVetor(String , int[]).
		exibirVetor("\n\nVetor de números inteiros: ", numeros);
		
		// Exibe o vetor de números reais usando o método público estático toString da classe java.util.Arrays.
		System.out.printf("\n\nnúmeros desordenados: %s", Arrays.toString(numerosReais));
		
		// Classifica os números do vetor em ordem ascendente.
		Arrays.sort(numerosReais);
		
		/* 
		 * ATENÇÃO: A tentativa de classificar os cursos do vetor de objetos da classe Curso não irá funciona porque a execução do método 
		 *                      sort abaixo disparará uma exceção (um erro). O motivo dessa exceção se deve ao fato de que a classe Curso não 
		 *                      implementa a interface Comparable. Esse assunto será apresentado no capítulo 9.  
		 * 
		 * 					Arrays.sort(cursos);
		*/
		
		System.out.printf("\nnúmeros ordenados: %s", Arrays.toString(numerosReais));
		
		// Pesquisa o número 2.5 no vetor. 
		int posicao = pesquisarNumero(numerosReais, 2.5f);
		
		// Verifica se o número foi localizado. Exibe mensagem com o resultado da pesquisa.
		if (posicao >= 0)
			System.out.printf("\n\nO número 2.5 está armazenado na posição %d do vetor.", posicao);
		else
			System.out.printf("\n\nO número 2.5 não está armazenado no vetor.");

		// Pesquisa o número 7 no vetor. 
		posicao = pesquisarNumero(numerosReais, 7);

		// Verifica se o número foi localizado. Exibe mensagem com o resultado da pesquisa.
		System.out.printf("\n\nO número 7 %sestá armazenado na posição %d do vetor.", (posicao >= 0) ? "" : "não ", posicao);
	} // vetor()

	/**
	 * Pesquisa um número real no vetor. Em caso de sucesso retorna a posição onde o número está armazenado no vetor, se o número não for localizado retorna -1.
	 */
	public static int pesquisarNumero(float[] numerosReais, float numero) {
		// O método público estático binarySearch da classe java.util.Arrays exige que o vetor esteja ordenado. Essa é um exigência do algoritmo de pesquisa binária.
		return Arrays.binarySearch(numerosReais, numero);
	}

	/**
	 * Preenche o vetor com números inteiros sequenciais começando com o valor de inicio.
	 */
	public static void preencherVetor(int[] vetor, int inicio) {
		for (int indice = 0; indice < vetor.length; indice++)
			vetor[indice] = inicio++;
	}

	/**
	 * Exibe uma mensagem e o conteúdo de um vetor de caracteres no console.
	 */
	public static void exibirVetor(String mensagem, char[] vetor) {
		System.out.print(mensagem);
		
		// O loop for aprimorado não permite acessar os índices do vetor.
		for (char caractere : vetor)
			System.out.printf("%c  ", caractere);
	}

	/**
	 * Exibe uma mensagem e o conteúdo de um vetor de números inteiros no console.
	 */
	public static void exibirVetor(String mensagem, int[] vetor) {
		System.out.print(mensagem);
		
		// Como array é um objeto, ele possui a variável pública length que armazena o número de elementos do array.
		for (int indice = 0; indice < vetor.length; indice++)
			System.out.printf("%d  ", vetor[indice]);
	}
	
	/**
	 * Exibe uma mensagem e o conteúdo de um vetor de objetos no console.
	 */
	public static void exibirVetor(String mensagem, Object[] vetor) {
		System.out.print(mensagem);
		
		for (Object objeto : vetor)
			System.out.println(objeto);
	}
} // class Vetor