package ti.poo.cap6.vetor;

public class ArgumentosVariaveis {

	public static void main(String[] args) {
		argumentosVariaveis(); 
	}

	/**
	 * Com o recurso de listas de argumentos de tamanho variável é possível criar métodos que recebem um número não especificado de argumentos.
	 */
	public static void argumentosVariaveis() {
		System.out.printf("A soma de 0 e 0 = %1.0f\n", soma());
		System.out.printf("A soma de %1.16f e %1.16f = %1.16f\n",  Math.PI, Math.E, soma(Math.PI, Math.E));
		System.out.printf("A soma de 91, 15, 47, 83 e 29 = %1.0f\n", soma(91, 15, 47, 83, 29)); 
	}
	
	/**
	 * Soma uma lista de números de comprimento variável do tipo double e retorna a soma. 
	 */
	public static double soma(double... numeros) {
		double soma = 0;
		
		// O Java cria um vetor para armazenar os parâmetros passados para o método e guarda a referência do vetor na variável numeros.
		for (double numero : numeros)
			soma += numero;
		
		return soma;
	}
} // class ArgumentosVariaveis