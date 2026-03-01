package lpv.jvsr.modelo;

public class Serie {
	private String nomeDaSerie, nomeColunaTipo, nomeColunaValor;
	private String dadosColunaTipo[];
	private double[] dadosColunaValor;
	
	public Serie(String nomeDaSerie, String colunaTipo, String colunaValor, String[] dadosColunaTipo, double[] dadosColunaValor) {
		super();
		this.nomeDaSerie = nomeDaSerie;
		this.nomeColunaTipo = colunaTipo;
		this.nomeColunaValor = colunaValor;
		this.dadosColunaTipo = dadosColunaTipo;
		this.dadosColunaValor = dadosColunaValor;
	}
	
	public String getNomeDaSerie() {
		return nomeDaSerie;
	}
	public void setNomeDaSerie(String nomeDaSerie) {
		this.nomeDaSerie = nomeDaSerie;
	}
	
	public String getNomeColunaTipo() {
		return nomeColunaTipo;
	}

	public void setNomeColunaTipo(String nomeColunaTipo) {
		this.nomeColunaTipo = nomeColunaTipo;
	}

	public String getNomeColunaValor() {
		return nomeColunaValor;
	}

	public void setNomeColunaValor(String nomeColunaValor) {
		this.nomeColunaValor = nomeColunaValor;
	}

	public Double obterDadoDaColunaValor(int posicao) {
		return dadosColunaValor[ (posicao >= 0 && posicao < dadosColunaValor.length) ? posicao : null];
	}
	
	public String obterDadoDaColunaTipo(int posicao) {
		return dadosColunaTipo[ posicao >=0 && posicao < dadosColunaTipo.length ? posicao : null ];
	}
	
	public int getTamanhoVetorDadosColunaTipo() {
		return dadosColunaTipo.length;
	}
	
	public int getTamanhoVetorDadosColunaValor() {
		return dadosColunaValor.length;
	}


	public String obterSerie() {
		StringBuilder serie = new StringBuilder();
		serie.append(String.format("%s\n", nomeDaSerie));
		serie.append(String.format("%s ; %s\n", nomeColunaTipo, nomeColunaValor));
		for(int i = 0; i<dadosColunaValor.length; i++)
			serie.append(String.format( "%s ; %s\n", dadosColunaTipo[i], new String(String.format("%.2f", dadosColunaValor[i])).replace(',', '.') ) );

		return serie.toString();
	}
	
	public String toString() {
		return obterSerie();
	}
	
}
