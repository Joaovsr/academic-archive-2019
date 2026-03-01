package lpv.jvsr.planejamentofinanceiro.modelo;

import java.util.ArrayList;
import java.util.List;

public class FinancasMensal {
	private int id_financaMensal, id_orcamento;
	private String nomeMes;
	private Double totalDespesas, totalAPagar, totalPago, saldo, totalReceita; 
	private List<Despesa> despesaList = new ArrayList<Despesa>();
	private List<Receita> receitaList = new ArrayList<Receita>();

	public FinancasMensal(String nomeMes) {
		super();
		this.nomeMes = nomeMes;
		this.totalAPagar = 0.;
		this.totalPago = 0.;
		this.saldo = 0.;
		this.totalDespesas = 0.;
		this.totalReceita = 0.;
	}

	public int getId_orcamento() {
		return id_orcamento;
	}

	public void setId_orcamento(int id_orcamento) {
		this.id_orcamento = id_orcamento;
	}

	public int getId_financaMensal() {
		return id_financaMensal;
	}

	public void setId_financaMensal(int id_financaMensal) {
		this.id_financaMensal = id_financaMensal;
	}

	public Double getTotalReceita() {
		return totalReceita;
	}

	public void setTotalReceita(Double totalReceita) {
		this.totalReceita = totalReceita;
	}

	public String getNomeMes() {
		return nomeMes;
	}
	public void setNomeMes(String nomeMes) {
		this.nomeMes = nomeMes;
	}
	public Double getTotalDespesas() {
		return totalDespesas;
	}
	public void setTotalDespesas(Double totalDespesas) {
		this.totalDespesas = totalDespesas;
	}
	public Double getTotalAPagar() {
		return totalAPagar;
	}
	public void setTotalAPagar(Double totalAPagar) {
		this.totalAPagar = totalAPagar;
	}
	public Double getTotalPago() {
		return totalPago;
	}
	public void setTotalPago(Double totalPago) {
		this.totalPago = totalPago;
	}
	public Double getSaldo() {
		return saldo;
	}
	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}
	
	public List<Despesa> getDespesaList() {
		return despesaList;
	}

	public List<Receita> getReceitaList() {
		return receitaList;
	}

	public boolean adicionarDespesa(Despesa despesa) {
		return despesaList.add(despesa);
	}

	public boolean adicionarReceita(Receita receita) {
		return receitaList.add(receita);
	}

	public boolean atualizarDespesa(Despesa despesa) {
		int posicao = despesaList.indexOf(despesa);
		if(posicao >=0) {
			despesaList.set(posicao, despesa);
			return true;
		}
		return false;
	}

	public boolean atualizarReceita(Receita receita) {
		int posicao = receitaList.indexOf(receita);

		if(posicao >=0) {
			receitaList.set(posicao, receita);
			return true;
		}
		return false;
	}

	public Despesa pesquisarDespesa(Despesa despesa) {
		return despesaList.contains(despesa) ? despesaList.get(despesaList.indexOf(despesa)) : null;
	}

	public Receita pesquisarReceita(Receita receita) {
		return receitaList.contains(receita) ? receitaList.get(receitaList.indexOf(receita)) : null;
	}

	public Receita pesquisarReceita(String tipoReceita) {
		for(Receita receita : receitaList) 
			if(tipoReceita.equalsIgnoreCase(receita.getTipo()))
				return receita;

		return null;
	}

	public Despesa pesquisarDespesa(int index) {
		for(Despesa despesa : despesaList) 
			if(index == despesa.getIndex())
				return despesa;

		return null;
	}

	public boolean removerDespesa(int index) {
		return despesaList.remove(index) != null ? true : false;
	}


	@Override
	public boolean equals(Object obj) {
		if (obj instanceof FinancasMensal)
			return nomeMes.equalsIgnoreCase( ((FinancasMensal) obj).nomeMes );
		else 
			return false;
	}
	
	public void atualizarValoresRelacionadosAReceita() {
		totalReceita = 0.;
		
		for(Receita receita : receitaList) 
			totalReceita += receita.getValor();
		
		saldo = totalReceita - totalPago;
	}

	public void atualizarValoresRelacionadosADespesa() {
		totalAPagar = 0.;
		totalPago = 0. ;
		totalDespesas = 0.;

		for(Despesa despesa : despesaList) {
			if (despesa.getSituacao().isBlank())
				totalAPagar += despesa.getValor();
			else
				totalPago += despesa.getValor();
			
			totalDespesas += despesa.getValor();
		}
		
		saldo = totalReceita - totalPago;
	}
}
