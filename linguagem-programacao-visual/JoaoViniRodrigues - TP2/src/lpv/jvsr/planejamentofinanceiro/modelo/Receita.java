package lpv.jvsr.planejamentofinanceiro.modelo;

public class Receita {
	private int id_receita, id_financaMensal, id_orcamento;
	private String tipo;
	private Double valor;
	
	public Receita() {}
	
	public Receita(String tipo, Double valor) {
		super();
		this.tipo = tipo;
		this.valor = valor;
	}
	
	public int getId_receita() {
		return id_receita;
	}

	public void setId_receita(int id_receita) {
		this.id_receita = id_receita;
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

	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public Double getValor() {
		return valor;
	}
	public void setValor(Double valor) {
		this.valor = valor;
	}

	@Override
	public String toString() {
		return String.format("Receita [tipo=%s, valor=%s]", tipo, valor);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Receita)
			return tipo.equalsIgnoreCase( ((Receita) obj).tipo );
		else 
			return false;
	}
}//class Receita
