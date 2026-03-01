package lpv.jvsr.gui.graficos;

import java.awt.Graphics;

import lpv.jvsr.modelo.Grafico;

public class JPanelGraficoColunas extends JPanelGrafico {
	
	public JPanelGraficoColunas(Grafico grafico) {
		super(grafico);
	}
	
	@Override
	protected void paintComponent(Graphics g) {

		super.paintComponent(g);

		//Desenha os valores 
		for(int i=0, posicaoXColuna = x1+20; i<grafico.getQuantidadeDeSeries() ;i++, posicaoXColuna+=largura) {
			for(int j=0; j< grafico.obterSerie(i).getTamanhoVetorDadosColunaValor(); j++) {
				g.setColor(colunasColor[i]);
				double valor = grafico.obterSerie(i).obterDadoDaColunaValor(j);
				int altura = (int) Math.floor ( valor/grandeza * espacamentoEntreNumeros );
				
				g.fillRect(posicaoXColuna+espacamentoEntreColunas*(j), y2 - altura, largura, (altura != 0) ? altura : 2);
			}
		}

	}
	
}
