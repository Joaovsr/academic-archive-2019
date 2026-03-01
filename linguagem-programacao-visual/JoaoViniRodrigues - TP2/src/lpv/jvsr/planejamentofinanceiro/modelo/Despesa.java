package lpv.jvsr.planejamentofinanceiro.modelo;

public class Despesa {
	private int id_despesa, id_financaMensal, id_orcamento;
	private int index;
	private String data, descricao, situacao;
	private Double valor;
	
	public Despesa(int index) {
		super();
		this.index = index;
		this.data = "";
		this.descricao = "";
		this.situacao = "";
		this.valor = 0.;
	}
	
	public Despesa(int index, String data, String descricao, String situacao, Double valor) {
		super();
		this.index = index;
		this.data = data;
		this.descricao = descricao;
		this.situacao = situacao;
		this.valor = valor;
	}
	
	public int getId_despesa() {
		return id_despesa;
	}

	public void setId_despesa(int id_despesa) {
		this.id_despesa = id_despesa;
	}

	public int getId_financaMensal() {
		return id_financaMensal;
	}

	public void setId_financaMensal(int id_financaMensal) {
		this.id_financaMensal = id_financaMensal;
	}

	public int getId_orcamento() {
		return id_orcamento;
	}

	public void setId_orcamento(int id_orcamento) {
		this.id_orcamento = id_orcamento;
	}

	public int getIndex() {
		return index;
	}

	public void setIndex(int index) {
		this.index = index;
	}

	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	public String getSituacao() {
		return situacao;
	}
	public void setSituacao(String situacao) {
		this.situacao = situacao;
	}
	public Double getValor() {
		return valor;
	}
	public void setValor(Double valor) {
		this.valor = valor;
	}

	@Override
	public String toString() {
		return String.format("Despesa [data=%s, descricao=%s, situacao=%s, valor=%s]", data, descricao, situacao,
				valor);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Despesa)
			return index == ((Despesa) obj).index ;
		else 
			return false;
	}
	//Retorna true caso os não foram preenchidos
	public boolean isInvalid() {
		return data == "" && descricao == "" && valor == 0.;
	}
}//class despesa
