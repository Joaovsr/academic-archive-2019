package tsi.too.solucao5;

import static javax.swing.JOptionPane.CLOSED_OPTION; 

import static tsi.too.es.EntradaESaida.lerNumeroReal;
import static tsi.too.es.EntradaESaida.lerNumeroInteiro;
import static tsi.too.es.EntradaESaida.msgInfo;
import static tsi.too.es.EntradaESaida.menu;

import static tsi.too.solucao5.CrescimentoDemografico.*;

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
 * Inicia o programa, exibe um menu para o usuário escolher que calculadora de crescimento demográfico ele deseja executar sobre, lê a população atual, a taxa de crescimento demográfica anual, o número de anos para 
 * estimativa de crescimento, calcula e exibe os valores estimados da população em anos. 
 */
public class CalculadoraCrescimentoDemografico {
	// Constantes para representar as strings literais.
	private static final String TITULO_PROGRAMA = "Crescimento Demográfico",
													CRESCIMENTO_DEMOGRAFICO = "Você deseja calcular o crescimento demográfico de que população?",
													POPULACAO_BRASILEIRA = "População Brasileira", 
													POPULACAO_MUNDIAL = "População Mundial",
												    POPULACAO_ATUAL[] = {String.format("População mundial atual em %s:", BILHOES), String.format("População brasileira atual em %s:", MILHOES)},
												    TAXA_CRESCIMENTO_DEMOGRAFICA_ANUAL[] =	{"Taxa de crescimento demográfica mundial anual (%):", "Taxa de crescimento demográfica brasileira anual (%):" },
												    ESTIMATIVA_CRESCIMENTO_DEMOGRAFICO[] = {"A população mundial estimada atual é de %1.2f bilhões de habitantes.\nA estimativa, em bilhões, para o(s) próximo(s) %d ano(s) será de:",
												  																								    "A população brasileira estimada atual é de %1.2f milhões de habitantes.\nA estimativa, em milhões, para o(s) próximo(s) %d ano(s) será de:"	},
												    ANOS_ESTIMATIVA_CRESCIMENTO_DEMOGRAFICO = "Em quantos anos deseja obter a estimativa de crescimento demográfico:";
	
	private CrescimentoDemografico crescimentoDemografico;

	/**
	 * Invoca a calculadora de crescimento demográfico.
	 */
	public CalculadoraCrescimentoDemografico() {
		calculadoraCrescimentoDemografico();
		System.exit(0);
	}

	public static void main(String[] args) {
		new CalculadoraCrescimentoDemografico();
	}

	/**
	 * Exibe um menu para o usuário escolher que calculadora de crescimento demográfico ele deseja executar sobre os dados fornecidos.
	 * Lê a população atual, a taxa de crescimento demográfica anual, calcula e exibe os valores estimados da população em anos.
	 */
	public void calculadoraCrescimentoDemografico() {
		String opcoes[] = {POPULACAO_MUNDIAL, POPULACAO_BRASILEIRA};
		
		// Cria o objeto CrescimentoDemografico fora do loop abaixo para evitar o consumo de memória (criação desse objeto em cada iteração do loop).
		crescimentoDemografico = new CrescimentoDemografico();
		
		while (true) {
			// Exibe um menu para o usuário escolher que crescimento demográfico ele deseja calcular sobre os dados fornecidos e verifica se o usuário cancelou essa operação.
			int opcao = menu(CRESCIMENTO_DEMOGRAFICO, TITULO_PROGRAMA, opcoes);
			if (opcao == CLOSED_OPTION) return; 
			
			// Lê a população atual e verifica se o usuário cancelou essa operação. 
			Float populacaoAtual = lerPopulacao(POPULACAO_ATUAL[opcao]);
			if (populacaoAtual == null) return;

			// Lê a taxa de crescimento demográfica anual e verifica se o usuário cancelou essa operação. 
			Float taxaCrescimentoDemograficaAnual = lerTaxaCrescimentoDemograficaAnual(TAXA_CRESCIMENTO_DEMOGRAFICA_ANUAL[opcao]);
			if (taxaCrescimentoDemograficaAnual == null) return;

			// Lê o número de anos para estimativa de crescimento demográfico anual.
			Integer anosEstimativa = lerAnosEstimativaCrescimentoDemografico(ANOS_ESTIMATIVA_CRESCIMENTO_DEMOGRAFICO);
			if (anosEstimativa == null) return;

			// Define os atributos do objeto CrescimentoDemografico com os valores fornecidos pelo usuário.
			crescimentoDemografico.setPopulacao(populacaoAtual); 
			crescimentoDemografico.setTaxaCrescimentoDemografica(taxaCrescimentoDemograficaAnual);
			crescimentoDemografico.setUnidade(opcao == 0 ? MILHOES : BILHOES);

			// Calcula os valores estimados da população em anos.
			float[] valoresEstimadosPopulacao = crescimentoDemografico.calcularCrescimentoDemografico(anosEstimativa);

			//  Exibe os valores estimados da população em anos.
			exibirCrescimentoDemografico(ESTIMATIVA_CRESCIMENTO_DEMOGRAFICO[opcao], valoresEstimadosPopulacao, populacaoAtual);
		}
	}
	
	/**
	 * Lê a população. 
	 */
	private Float lerPopulacao(String mensagem) {
		return lerNumeroReal(mensagem, TITULO_PROGRAMA);
	}
	
	/** 
	 * Lê a taxa de crescimento demográfica anual. 
	 */
	private Float lerTaxaCrescimentoDemograficaAnual(String mensagem) {
		return lerNumeroReal(mensagem, TITULO_PROGRAMA);
	}
	
	/**
	 * Lê o número de anos para estimativa de crescimento demográfico anual.
	 */
	private Integer lerAnosEstimativaCrescimentoDemografico(String mensagem) {
		return lerNumeroInteiro(mensagem, TITULO_PROGRAMA);
	}
	
	/**
	 * Exibe uma mensagem e os valores estimados da população em anos.
	 */
	private void exibirCrescimentoDemografico(String mensagem, float[] valoresEstimadosPopulacao, float populacaoAtual) {
		// Formata os dados para exibição.
		String resultado = String.format(mensagem, populacaoAtual, valoresEstimadosPopulacao.length);
		
		for (int indice = 0; indice < valoresEstimadosPopulacao.length; indice++)
			resultado +=  String.format("\n%d ano(s) = %1.2f", indice + 1, valoresEstimadosPopulacao[indice]);
		
		//  Exibe os valores estimados da população em anos.
		msgInfo(resultado, TITULO_PROGRAMA);
	}
} // class CalculadoraCrescimentoDemografico