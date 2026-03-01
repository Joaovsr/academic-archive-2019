package tsi.too.solucao5;

/**
 * Esta classe representa a população e a taxa de crescimento demográfica anual dessa população expressa em uma unidade definida por uma dessas constantes: MIL, MILHOES ou BILHOES.  
 */
public class CrescimentoDemografico {
	private float populacao, taxaCrescimentoDemografica;
	private String unidade; // Valores válidos definidos pelas constantes abaixo. 
	
	public static final String MIL = "mil", MILHOES =  "milhões", BILHOES = "bilhões";
	
	public CrescimentoDemografico() {
		unidade = MILHOES;
	}

	public CrescimentoDemografico(float populacao, float taxaCrescimentoDemografica) {
		this.populacao = populacao;
		this.taxaCrescimentoDemografica = taxaCrescimentoDemografica;
		this.unidade = MILHOES;
	}
	
	public CrescimentoDemografico(float populacao, float taxaCrescimentoDemografica, String unidade) {
		this.populacao = populacao;
		this.taxaCrescimentoDemografica = taxaCrescimentoDemografica;
		this.unidade = unidade;
	}

	public float getPopulacao() {
		return populacao;
	}

	public void setPopulacao(float populacao) {
		this.populacao = populacao;
	}

	public float getTaxaCrescimentoDemografica() {
		return taxaCrescimentoDemografica;
	}

	public void setTaxaCrescimentoDemografica(float taxaCrescimentoDemografica) {
		this.taxaCrescimentoDemografica = taxaCrescimentoDemografica;
	}

	public String getUnidade() {
		return unidade;
	}

	public void setUnidade(String unidade) {
		this.unidade = unidade;
	}

	@Override
	public String toString() {
		return String.format("População: %1.2f %s, Taxa de crescimento demográfica: %1.2f %", populacao, unidade, taxaCrescimentoDemografica);
	}
	
	/**
	 * Calcula o crescimento demográfico baseado nos atributos deste objeto. 
	 * Os valores são estimados de um até x anos, onde x é o valor definido pelo parâmetro anosEstimativa.
	 */
	public float[] calcularCrescimentoDemografico(int anosEstimativa) {
		return calcularEstimativaCrescimentoDemografico(populacao, taxaCrescimentoDemografica, anosEstimativa);
	}
	
	/**
	 * Calcula o crescimento demográfico baseado na população atual e na taxa de crescimento demográfica anual da população. 
	 * Os valores são estimados de um até x anos, onde x é o valor definido pelo parâmetro anosEstimativa.
	 */
	public static float[] calcularCrescimentoDemografico(float populacao, float taxaCrescimentoDemograficaAnual, int anosEstimativa) {
		return calcularEstimativaCrescimentoDemografico(populacao, taxaCrescimentoDemograficaAnual, anosEstimativa);
	}
	
	/**
	 * Calcula o crescimento demográfico baseado nos atributos do objeto CrescimentoDemografico especificado via parâmetro. 
	 * Os valores são estimados de um até x anos, onde x é o valor definido pelo parâmetro anosEstimativa.
	 */
	public static float[] calcularCrescimentoDemografico(CrescimentoDemografico crescimentoDemografico, int anosEstimativa) {
		return calcularEstimativaCrescimentoDemografico(crescimentoDemografico.getPopulacao(), crescimentoDemografico.getTaxaCrescimentoDemografica(), anosEstimativa);
	}

	/**
	 * Calcula o crescimento demográfico baseado na população atual e na taxa de crescimento demográfica anual da população. 
	 * Os valores são estimados de um até x anos, onde x é o valor definido pelo parâmetro anosEstimativa.
	 */
	private static float[] calcularEstimativaCrescimentoDemografico(float populacaoAtual, float taxaCrescimentoDemografica, int anosEstimativa) {
		float valoresEstimadosPopulacaoMundial[] = new float[anosEstimativa];
		
		
		for (int ano = 1; ano <= anosEstimativa; ano++) {
			valoresEstimadosPopulacaoMundial[ano - 1] = populacaoAtual * (1 + taxaCrescimentoDemografica / 100);
			populacaoAtual = valoresEstimadosPopulacaoMundial[ano - 1];
		}
		return valoresEstimadosPopulacaoMundial;
	}
} // class CrescimentoDemografico
