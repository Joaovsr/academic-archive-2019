package lpv.exercicio4;

import java.util.ArrayList;
import java.util.List;

public class DisciplinaList {
	private List<Disciplina> disciplinasList;
	
	public DisciplinaList() {
		disciplinasList = new ArrayList<>();
	}
	
	public boolean adicionar(Disciplina disciplina) {
		return disciplinasList.add(disciplina);
	}
	
	public boolean atualizar(Disciplina disciplina) {
		int posicao = disciplinasList.indexOf(disciplina);
		if(posicao >=0) {
			disciplinasList.set(posicao, disciplina);
			return true;
		}
		return false;
	}
	
	public Disciplina pesquisar(Disciplina disciplina) {
		return disciplinasList.contains(disciplina) ? disciplina : null;
	}
	
	public Disciplina pesquisar(String nome) {
		for(Disciplina disciplina : disciplinasList) 
			if(nome.equalsIgnoreCase(disciplina.getNome()))
				return disciplina;
		
		return null;
	}
	
}
