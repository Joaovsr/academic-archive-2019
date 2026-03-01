package lpv.jvsr.modelo;

import java.util.ArrayList;
import java.util.List;

public class Grafico {
	private String titulo;
	private List<Serie> serieList;
	
	public Grafico(String titulo) {
		this.titulo = titulo;
		serieList = new ArrayList<Serie>();
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public void addSerie(Serie serie) {
		serieList.add(serie);
	}
	
	public Serie obterSerie(int posicao) {
		return serieList.get(posicao);
	}

	public int getQuantidadeDeSeries() {
		return serieList.size();
	}
	
	public int obterNumeroDeColunasTotais() {
		int numeroDeColunas=0;
		for(int i=0; i<serieList.size();i++) 
			for(int j=0; j < serieList.get(i).getTamanhoVetorDadosColunaValor() ;j++) 
				 numeroDeColunas++;
		
		return numeroDeColunas;
	}
	
	@Override
	public String toString() {
		StringBuilder graficoString = new StringBuilder();
		graficoString.append(String.format("%s\n", titulo));

		for(Serie serie : serieList) 
			graficoString.append( String.format("%s\n", serie.obterSerie()) );
		
		return graficoString.toString().trim();
	}
	
	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Grafico)
			return titulo.equalsIgnoreCase( ((Grafico) obj).titulo );
		else 
			return false;
	}
	
}
