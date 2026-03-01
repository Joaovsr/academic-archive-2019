package ti.poo.calculardias;

public class TestarMes {

	public static void main(String[] args) {
		testarMes();
	}

	public static void testarMes() {
		byte um = 1, outubro = 10, vinteEDois = 22, doze = 12, quarentaECinco = 45;
		
		// Cria os objetos da classe Mes.
		Mes mes = new Mes(), dezembro = new Mes("Dezembro", Byte.valueOf("31"), doze);
		
		// Exibe os atributos do objeto Mes.
		System.out.println(mes);
		System.out.println(dezembro);
		
		// Tenta definir um nome, um número e um número de dias do mês com valores inválidos.
		mes.setNome("teste");
		mes.setNumero(quarentaECinco);
		mes.setNumeroDias(Byte.valueOf("34"));

		System.out.println(mes);
		
		/*
		 * Testa as 4 versões sobrecarregadas do método calcularDias.
		 * 
		 * Versão 1: teste do método calcularDias().
		 */
		System.out.printf("\nO número de dias de 01/01/2020 até %s = %d dias\n", Data.hoje(), Mes.calcularDias());
		
		// Versão 2: teste do método calcularDias(byte, byte).
		System.out.printf("O número de dias de %02d/%02d até %s = %d dias\n", um, outubro, Data.hoje(), Mes.calcularDias(um, outubro));
		
		// Versão 3: teste do método calcularDias(byte, String).
		System.out.printf("O número de dias de 22/março até %s = %d dias\n", Data.hoje(), Mes.calcularDias(vinteEDois, "março"));
		
		// Versão 4: teste do método calcularDias(String).
		System.out.printf("O número de dias de 01/11/2020 até %s = %d dias\n", Data.hoje(), Mes.calcularDias("01/11/2020"));
		System.out.printf("O número de dias de 01/01/2019 até %s = %d dias\n", Data.hoje(), Mes.calcularDias("01/01/2019"));
		System.out.printf("O número de dias de 01/01/2010 até %s = %d dias\n", Data.hoje(), Mes.calcularDias("01/01/2010"));
		System.out.printf("O número de dias de 01/01/2000 até %s = %d dias\n", Data.hoje(), Mes.calcularDias("01/01/2000"));
		System.out.printf("O número de dias de 15/11/2019 até %s = %d dias\n", Data.hoje(), Mes.calcularDias("15/11/2019"));
	} 
} // class TestarMes
