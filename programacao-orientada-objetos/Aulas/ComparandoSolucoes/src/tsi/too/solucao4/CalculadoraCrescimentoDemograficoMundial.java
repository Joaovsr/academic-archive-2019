package tsi.too.solucao4;

import static tsi.too.es.EntradaESaida.lerNumeroReal;
import static tsi.too.es.EntradaESaida.lerNumeroInteiro;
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
 * Inicia o programa, lê a população mundial atual, a taxa de crescimento demográfica mundial anual, o número de anos para estimativa de crescimento, calcula e exibe os valores estimados da população mundial em anos. 
 */
public class CalculadoraCrescimentoDemograficoMundial {
	// Constantes para representar as strings literais.
	private static final String TITULO_PROGRAMA = "Crescimento demográfico mundial",
												    POPULACAO_MUNDIAL_ATUAL = "População mundial atual em bilhões:",
												    TAXA_CRESCIMENTO_DEMOGRAFICA_MUNDIAL_ANUAL =	"Taxa de crescimento demográfica mundial anual (%):",
												    ESTIMATIVA_CRESCIMENTO_DEMOGRAFICO_MUNDIAL = "A população mundial estimada atual é de %1.2f bilhões de habitantes.\nA estimativa, em bilhões, para o(s) próximo(s) %d ano(s) será de:",
												    ANOS_ESTIMATIVA_CRESCIMENTO_DEMOGRAFICO_MUNDIAL = "Em quantos anos deseja obter a estimativa de crescimento demográfico:";
	
	public static void main(String[] args) {
		calculadoraCrescimentoDemograficoMundial();
		System.exit(0); 
	}

	/**
	 * Lê a população mundial atual, a taxa de crescimento demográfica mundial anual, calcula e exibe os valores estimados da população mundial em anos.
	 */
	public static void calculadoraCrescimentoDemograficoMundial() {
		while (true) { 
			// Lê a população mundial atual e verifica se o usuário cancelou essa operação. 
			Float populacaoMundialAtual = lerPopulacaoMundial();
			if (populacaoMundialAtual == null) return;

			// Lê a taxa de crescimento demográfica mundial anual e verifica se o usuário cancelou essa operação. 
			Float taxaCrescimentoDemograficaMundialAnual = lerTaxaCrescimentoDemograficaMundialAnual();
			if (taxaCrescimentoDemograficaMundialAnual == null) return;

			// Lê o número de anos para estimativa de crescimento demográfico mundial anual.
			Integer anosEstimativa = lerAnosEstimativaCrescimentoDemograficoMundial();
			if (anosEstimativa == null) return;
			
			// Calcula os valores estimados da população mundial em anos.
			float[] valoresEstimadosPopulacaoMundial = calculaValoresEstimadosPopulacaoMundial(populacaoMundialAtual, taxaCrescimentoDemograficaMundialAnual, anosEstimativa);

			//  Exibe os valores estimados da população mundial em anos.
			exibirCrescimentoDemograficoMundial(valoresEstimadosPopulacaoMundial, populacaoMundialAtual);
		}
	}
	
	/**
	 * Lê a população mundial. 
	 */
	private static Float lerPopulacaoMundial() {
		return lerNumeroReal(POPULACAO_MUNDIAL_ATUAL, TITULO_PROGRAMA);
	}
	
	/** 
	 * Lê a taxa de crescimento demográfica mundial anual. 
	 */
	private static Float lerTaxaCrescimentoDemograficaMundialAnual() {
		return lerNumeroReal(TAXA_CRESCIMENTO_DEMOGRAFICA_MUNDIAL_ANUAL , TITULO_PROGRAMA);
	}
	
	/**
	 * Lê o número de anos para estimativa de crescimento demográfico mundial anual.
	 */
	private static Integer lerAnosEstimativaCrescimentoDemograficoMundial() {
		return lerNumeroInteiro(ANOS_ESTIMATIVA_CRESCIMENTO_DEMOGRAFICO_MUNDIAL, TITULO_PROGRAMA);
	}
	
	/**
	 * Calcula os valores estimados da população mundial de um até x anos, onde x é o valor definido pelo parâmetro anosEstimativa.
	 */
	private static float[] calculaValoresEstimadosPopulacaoMundial(float populacaoMundialAtual, float taxaCrescimentoDemograficaMundialAnual, int anosEstimativa) {
		float valoresEstimadosPopulacaoMundial[] = new float[anosEstimativa];
		
		for (int ano = 1; ano <= anosEstimativa; ano++) {
			valoresEstimadosPopulacaoMundial[ano - 1] = populacaoMundialAtual * (1 + taxaCrescimentoDemograficaMundialAnual / 100);
			populacaoMundialAtual = valoresEstimadosPopulacaoMundial[ano - 1];
		}
		return valoresEstimadosPopulacaoMundial;
	}
	
	/**
	 * Exibe os valores estimados da população mundial em anos.
	 */
	private static void exibirCrescimentoDemograficoMundial(float[] valoresEstimadosPopulacaoMundial, float populacaoMundialAtual) {
		// Formata os dados para exibição.
		String resultado = String.format(ESTIMATIVA_CRESCIMENTO_DEMOGRAFICO_MUNDIAL, populacaoMundialAtual, valoresEstimadosPopulacaoMundial.length);
		
		for (int indice = 0; indice < valoresEstimadosPopulacaoMundial.length; indice++)
			resultado +=  String.format("\n%d ano(s) = %1.2f", indice + 1, valoresEstimadosPopulacaoMundial[indice]);
		
		//  Exibe os valores estimados da população mundial em anos.
		msgInfo(resultado, TITULO_PROGRAMA);
	}
} // class CalculadoraCrescimentoDemograficoMundial