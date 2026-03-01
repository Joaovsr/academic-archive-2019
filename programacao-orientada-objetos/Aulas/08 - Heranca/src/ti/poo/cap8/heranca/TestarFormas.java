package ti.poo.cap8.heranca;

import ti.poo.cap8.heranca.forma.Circulo;
import ti.poo.cap8.heranca.forma.Forma;
import ti.poo.cap8.heranca.forma.Forma2D;
import ti.poo.cap8.heranca.forma.FormaGeometrica;
import ti.poo.cap8.heranca.forma.Quadrado;

public class TestarFormas {

	public static void main(String[] args) {
		testarFormas();
	}

	public static void testarFormas() {
		// Cria os objetos da hierarquia de classes Forma.
		Forma forma = new Forma(); 
		Forma2D forma2d = new Forma2D();
		Quadrado quadrado = new Quadrado(8);
		Circulo circulo = new Circulo(5);
		
		// Array de objetos da superclasse Forma.
		FormaGeometrica formasGeometricas[] = {new Quadrado(4), new Circulo(2)};
		
		/*
		 * O acesso protegido não permite acesso em um pacote diferente de definição da classe.
		 * 
		 * forma2d.nome = "";
		 */
		
		// Exibe os atributos dos objetos usando a referência do objeto.
		System.out.println(forma);
		System.out.println(forma2d);
		System.out.println(quadrado);
		System.out.println(circulo);
		
		System.out.printf("\nÁrea do %s = %1.2f cm²\n", quadrado.getNome(), quadrado.area());
		System.out.printf("Área do %s = %1.2f cm²\n\n", circulo.getNome(), circulo.area());
		
		// Exibe os atributos de um objeto de subclasse usando a referência da superclasse, porque todo objeto de subclasse é um objeto da superclasse.
		forma = quadrado;
		System.out.println(forma);
		
		// Verifica se o tipo de dado do objeto acessado via a referência forma é do tipo Quadrado.   
		if (forma instanceof Quadrado)
			quadrado = (Quadrado)forma; // Um objeto de superclasse não é um objeto de subclasse, por isso o uso do downcast (coerção de um supertipo para um subtipo).
		else
			System.out.println("\nERRO: Não é possível converter a referência de um objeto que não é Quadrado na referência de um objeto Forma.");
		
		// Verifica se o tipo de dado do objeto acessado via a referência forma é do tipo Circulo.
		if (forma instanceof Circulo)
			circulo = (Circulo)forma; // Um objeto de superclasse não é um objeto de subclasse, por isso o uso do downcast (coerção de um supertipo para um subtipo).
		else
			System.out.println("\nERRO: Não é possível converter a referência de um objeto que não é Circulo na referência de um objeto Forma.");
		
		// Exibe os atributos de um objeto de subclasse usando a referência da superclasse, porque todo objeto de subclasse é um objeto da superclasse.
		forma = circulo;
		System.out.printf("\n%s\n", forma.toString());
		
		// Exibe os atributos dos objetos de subclasse Quadrado e Circulo usando a referência da superclasse FormaGeometrica.
		for(FormaGeometrica formaGeometrica : formasGeometricas)
			System.out.printf("\nÁrea do %s: %1.2f cm²", formaGeometrica.getNome(), formaGeometrica.area());
	} // testarFormas()
}//class TestarFormas 
