package lpv.jvsr.gui.graficos;

import java.awt.Graphics;

import lpv.jvsr.modelo.Grafico;

public class JPanelGraficoLinhas extends JPanelGrafico {
	
	public JPanelGraficoLinhas(Grafico grafico) {
		super(grafico);
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		
		super.paintComponent(g);
		
		//Desenha as colunas
		for(int i=0, posicaoXColuna = x1+20; i<grafico.getQuantidadeDeSeries() ;i++, posicaoXColuna+=largura) {
			double valorAnterior = 0;
			for(int j=0; j< grafico.obterSerie(i).getTamanhoVetorDadosColunaValor(); j++) {
				if (j==0) {
					valorAnterior = grafico.obterSerie(i).obterDadoDaColunaValor(j);
					continue;
				}
				
				g.setColor(colunasColor[i]);
				double valor = grafico.obterSerie(i).obterDadoDaColunaValor(j);
				int altura = (int) Math.floor ( valor/grandeza * espacamentoEntreNumeros );
				int alturaAnterior = (int) Math.floor ( valorAnterior/grandeza * espacamentoEntreNumeros );
				valorAnterior = valor;
				g.drawLine(posicaoXColuna+espacamentoEntreColunas*(j-1), y2 - alturaAnterior, posicaoXColuna+espacamentoEntreColunas*(j), y2 - altura);
				
			}
		}
	}
	
} 
