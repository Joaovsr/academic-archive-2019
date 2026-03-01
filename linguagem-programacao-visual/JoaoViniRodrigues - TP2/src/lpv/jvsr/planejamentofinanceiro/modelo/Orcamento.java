package lpv.jvsr.planejamentofinanceiro.modelo;

import java.util.ArrayList;
import java.util.List;

public class Orcamento {
	private int id_orcamento;

	private String titulo;
	private List<FinancasMensal> financasMesList = new ArrayList<FinancasMensal>();

	public Orcamento(String titulo) {
		super();
		this.titulo = titulo;
	}

	public int getId_orcamento() {
		return id_orcamento;
	}

	public void setId_orcamento(int id_orcamento) {
		this.id_orcamento = id_orcamento;
	}
	
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public boolean adicionarFinanca(FinancasMensal financa) {
		return financasMesList.add(financa);
	}
	
	public boolean atualizarFinanca(FinancasMensal financa) {
		int posicao = financasMesList.indexOf(financa);
		if(posicao >=0) {
			financasMesList.set(posicao, financa);
			return true;
		}
		return false;
	}
	
	public List<FinancasMensal> getFinancasMesList() {
		return financasMesList;
	}

	public void setFinancasMesList(List<FinancasMensal> financasMesList) {
		this.financasMesList = financasMesList;
	}

	public FinancasMensal pesquisar(FinancasMensal financa) {
		return financasMesList.contains(financa) ? financa : null;
	}
	
	public FinancasMensal pesquisar(String tituloFinanca) {
		for(FinancasMensal financa : financasMesList) 
			if(tituloFinanca.equalsIgnoreCase(financa.getNomeMes()))
				return financa;
		
		return null;
	}

}
