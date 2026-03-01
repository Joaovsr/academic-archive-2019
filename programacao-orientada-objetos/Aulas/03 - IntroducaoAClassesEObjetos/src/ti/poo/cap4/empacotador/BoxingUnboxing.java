package ti.poo.cap4.empacotador;

public class BoxingUnboxing {
	public static void main(String[] args) {
		boxingUnboxing(); 	
	}

	public static void boxingUnboxing() {
		// Cria os objetos das classes empacotadoras de tipo primitivo Integer, Float, Boolean e Character.
		Integer numeroInteiro = Integer.valueOf(5);
		Float numeroReal = Float.valueOf(2.5f);
		Boolean verdadeiro = Boolean.valueOf(true);
		Character caractereA = Character.valueOf('A');
		
		// Exibe, via toString, os valores de tipo primitivo armazenados (empacotados) nos objetos criados acima. 
		System.out.println("numeroInteiro = " + numeroInteiro.toString());
		System.out.println("numeroReal = " + numeroReal);
		System.out.println("verdadeiro = " + verdadeiro);
		System.out.println("caractereA = " + caractereA);
		
		/* O Java 5 (1.5) introduziu o recurso autoboxing e autounboxing que permite misturar tipos primitivos e os tipos por referência das classes empacotadoras desses tipos primitivos.
		 * Atribuir uma variável do tipo int a uma referência de um objeto Integer é chamado de autoboxing.
		 * 
		 * Exemplo: 
		 * 					int i = 10;
		 *                   	Integer integer = i;
		 *                    
		 * Atribuir uma referência de um objeto Integer a uma variável do tipo int é chamado de autounboxing.
		 * 
		 * Exemplo:
		 * 					i = integer; 
		 * 
		 * O código abaixo usa o recurso autounboxing para iniciar as variáveis de tipo primitivo.
		 */
		int numberInt = numeroInteiro;
		float numberFloat = numeroReal;
		boolean falso = !verdadeiro;
		char letraA = caractereA;
		
		// O código abaixo usa o recurso autoboxing para criar e iniciar um objeto de uma classe empacotadora de tipo primitivo.
		Character letraB = (char) (letraA + 1);
		Integer integer = numberInt;
		Float pi = 3.141592F;
		
		// Exibe os valores de tipo primitivo. 
		System.out.printf("\nnumberInt = %d\n", numberInt);
		System.out.printf("numberFloat = %1.1f\n", numberFloat);
		System.out.printf("falso = %b\n", falso);
		System.out.printf("letraA = %c\n", letraA);
		System.out.printf("\nletraB = %c\n", letraB);
		
		// Exibe os valores de tipo primitivo armazenados (empacotados) nos objetos via o recurso autounboxing.
		System.out.printf("\nletraB = %c\n", letraB);
		System.out.printf("letraA = %c\n", letraA);
		System.out.printf("integer = %d\n", integer);
		System.out.printf("pi = %1.6f\n", pi);
	} // boxingUnboxing()
} // class BoxingUnboxing 