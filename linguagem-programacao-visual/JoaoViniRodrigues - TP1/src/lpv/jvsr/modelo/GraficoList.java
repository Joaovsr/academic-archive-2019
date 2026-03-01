package lpv.jvsr.modelo;

import java.util.ArrayList;
import java.util.List;

public class GraficoList {
	private List<Grafico> graficoList;
	
	public GraficoList() {
		graficoList = new ArrayList<>();
	}
	
	public boolean adicionar(Grafico grafico) {
		return graficoList.add(grafico);
	}
	
	public boolean atualizar(Grafico grafico) {
		int posicao = graficoList.indexOf(grafico);
		if(posicao >=0) {
			graficoList.set(posicao, grafico);
			return true;
		}
		return false;
	}
	
	public Grafico pesquisar(Grafico grafico) {
		return graficoList.contains(grafico) ? grafico : null;
	}
	
	public Grafico pesquisar(String titulo) {
		for(Grafico grafico : graficoList) 
			if(titulo.equalsIgnoreCase(grafico.getTitulo()))
				return grafico;
		
		return null;
	}
}
