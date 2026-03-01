package tsi.too.solucao3;

import static tsi.too.es.EntradaESaida.lerNumeroReal;
import static tsi.too.es.EntradaESaida.msgInfo;

/*
 * - Descrição do problema
 * 
 * 			Calculadora de crescimento demográfico mundial: Utilize a Web para determinar a população mundial atual e a taxa de crescimento demográfica mundial anual. 
 *  			Escreva um aplicativo que introduza esses valores e, então, que exiba a população mundial estimada depois de um, dois, três, quatro e cinco anos.
 *  
 *  - Pesquisa web
 *  
 *  			Os dados a seguir foram obtidos em: https://www.ufjf.br/ladem/2019/06/18/a-revisao-2019-das-projecoes-populacionais-da-onu-para-o-seculo-xxi-artigo-de-jose-eustaquio-diniz-alves/
 *  
 *  			População mundial estimada para 2019 = 7,70 bilhões
 *                                                                              2020 = 7,79  bilhões
 *                                                                    			 2023 = 8 bilhões
 *  			Taxa de crescimento demográfica mundial = 1,1% ao ano
 */

/**
 * Inicia o programa, lê a população mundial atual, a taxa de crescimento demográfica mundial anual, calcula e exibe os valores estimados da população mundial em um, dois, três, quatro e cinco anos. 
 */
public class CalculadoraCrescimentoDemograficoMundial {
	
	public static void main(String[] args) {
		calculadoraCrescimentoDemograficoMundial();
		System.exit(0); 
	}

	/**
	 * Lê a população mundial atual, a taxa de crescimento demográfica mundial anual, calcula e exibe os valores estimados da população mundial em um, dois, três, quatro e cinco anos.
	 */
	public static void calculadoraCrescimentoDemograficoMundial() {
		while (true) { 
			// Lê a população mundial atual e verifica se o usuário cancelou essa operação. 
			Float populacaoMundialAtual = lerPopulacaoMundial();
			if (populacaoMundialAtual == null) return;

			// Lê a taxa de crescimento demográfica mundial anual e verifica se o usuário cancelou essa operação. 
			Float taxaCrescimentoDemograficaMundialAnual = lerTaxaCrescimentoDemograficaMundialAnual();
			if (taxaCrescimentoDemograficaMundialAnual == null) return;

			// Calcula os valores estimados da população mundial em um, dois, três, quatro e cinco anos.
			float[] valoresEstimadosPopulacaoMundial = calculaValoresEstimadosPopulacaoMundial(populacaoMundialAtual, taxaCrescimentoDemograficaMundialAnual);

			//  Exibe os valores estimados da população mundial em um, dois, três, quatro e cinco anos.
			exibirCrescimentoDemograficoMundial(valoresEstimadosPopulacaoMundial, populacaoMundialAtual);
		}
	}
	
	/**
	 * Lê a população mundial. 
	 */
	public static Float lerPopulacaoMundial() {
		return lerNumeroReal("População mundial atual em bilhões:", "Crescimento demográfico mundial");
	}
	
	/** 
	 * Lê a taxa de crescimento demográfica mundial anual. 
	 */
	public static Float lerTaxaCrescimentoDemograficaMundialAnual() {
		return lerNumeroReal("Taxa de crescimento demográfica mundial anual (%):", "Crescimento demográfico mundial");
	}
	
	/**
	 * Calcula os valores estimados da população mundial em um, dois, três, quatro e cinco anos.
	 */
	public static float[] calculaValoresEstimadosPopulacaoMundial(float populacaoMundialAtual, float taxaCrescimentoDemograficaMundialAnual) {
		float valoresEstimadosPopulacaoMundial[] = new float[5];
		
		for (int ano = 1; ano <= 5; ano++) {
			valoresEstimadosPopulacaoMundial[ano - 1] = populacaoMundialAtual * (1 + taxaCrescimentoDemograficaMundialAnual / 100);
			populacaoMundialAtual = valoresEstimadosPopulacaoMundial[ano - 1];
		}
		return valoresEstimadosPopulacaoMundial;
	}
	
	/**
	 * Exibe os valores estimados da população mundial em um, dois, três, quatro e cinco anos.
	 */
	public static void exibirCrescimentoDemograficoMundial(float[] valoresEstimadosPopulacaoMundial, float populacaoMundialAtual) {
		// Formata os dados para exibição.
		String resultado = String.format("A população mundial estimada atual é de %1.2f bilhões de habitantes.\nA estimativa, em bilhões, para os próximos 5 anos será de:", populacaoMundialAtual);
		
		for (int indice = 0; indice < valoresEstimadosPopulacaoMundial.length; indice++)
			resultado +=  String.format("\n%d ano(s) = %1.2f", indice + 1, valoresEstimadosPopulacaoMundial[indice]);
		
		//  Exibe os valores estimados da população mundial em um, dois, três, quatro e cinco anos.
		msgInfo(resultado, "Crescimento demográfico mundial");
	}
} // class CalculadoraCrescimentoDemograficoMundial