package lpv.exercicio4;

import lpv.exercicio4.gui.IgControleNota;

public class ControleNota {
	
	public ControleNota() {
		DisciplinaList disciplinaList = new DisciplinaList();
		new IgControleNota(disciplinaList);
	}
	
	public static void main(String[] args) {
		new ControleNota();
	}
	
}
