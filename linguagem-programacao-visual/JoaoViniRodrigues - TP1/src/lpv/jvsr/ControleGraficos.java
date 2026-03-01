package lpv.jvsr;

import lpv.jvsr.gui.IgControleGrafico;
import lpv.jvsr.modelo.GraficoList;

public class ControleGraficos {
	public ControleGraficos() {
		GraficoList graficoList = new GraficoList();
		
		new IgControleGrafico(graficoList);
	}
	
	public static void main(String[] args) {
		new ControleGraficos();
	}
}
