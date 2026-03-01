package lpv.jvsr.gui.graficos;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

import javax.swing.JColorChooser;
import javax.swing.JPanel;

import lpv.jvsr.modelo.Grafico;

public class JPanelGrafico extends JPanel {
	protected Grafico grafico;
	
	protected int x1 = 100, x2=830, y1=40, y2=380, 
			largura=8, espacamentoEntreNumeros = 32, espacamentoEntreColunas,
			espacamentoEntreLetras =10, numeroDeLinhas = 10, posicaoY = y2/2 - y1,
			grandeza, quantidadeDeSeries;
	
	protected Color colunasColor[];
	
	protected String nomeTipoValor, nomeColuna;
	
	public JPanelGrafico(Grafico grafico) {
		this.grafico = grafico;
		
		grandeza = obterGrandeza(numeroDeLinhas);
		nomeTipoValor = grafico.obterSerie(0).getNomeColunaValor();
		quantidadeDeSeries = grafico.getQuantidadeDeSeries();
		colunasColor = defineAsCores(quantidadeDeSeries);
		espacamentoEntreColunas = x2/(grafico.obterNumeroDeColunasTotais()/quantidadeDeSeries+1);
		
		this.addMouseListener(
				new MouseAdapter() {
					@Override
					public void mouseReleased(MouseEvent e) {
						if (e.getButton() == MouseEvent.BUTTON3) {
							for(int i=0; i< colunasColor.length; i++) {
								Color cor = JColorChooser.showDialog(JPanelGrafico.this, 
										String.format("Selecione a cor para a coluna%d", i+1), colunasColor[i]);
								if (cor == null)
									break;
								else
									colunasColor[i] = cor;

							}
							repaint();
						}
					}
				}
				);
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		//Desenha a linha y
		g.drawLine(x1, y1, x1, y2);
		
		//Deesenha a linha x
		g.drawLine(x1, y2, x2, y2);
		
		//Muda a fonte
		g.setFont(new Font(Font.DIALOG, Font.BOLD, 12));
		
		//Desenha a nome do tipo de valor
		for (int marcacao = posicaoY, numero=0; numero < nomeTipoValor.length(); numero++, marcacao += espacamentoEntreLetras)
			g.drawString(String.format("%c",nomeTipoValor.charAt(numero)), 20, marcacao);

		//Desenha o nome das colunas
		for(int i=0, marcacaoX = x1+25; i<grafico.obterSerie(0).getTamanhoVetorDadosColunaTipo(); i++,marcacaoX +=espacamentoEntreColunas) {
			nomeColuna = grafico.obterSerie(0).obterDadoDaColunaTipo(i);
			
			for(int marcacaoY = y2+25,numero = 0; numero < nomeColuna.length(); numero++, marcacaoY += espacamentoEntreLetras)
				g.drawString(String.format("%c",nomeColuna.charAt(numero) ), marcacaoX, marcacaoY);
		}
		
		//Desenha Marcações de referências
		for (int linhaMarcacao = y1 + 20, numero = numeroDeLinhas; numero >= 0; numero--, linhaMarcacao += espacamentoEntreNumeros)
			g.drawLine(x1 - 2, linhaMarcacao, x1, linhaMarcacao);
		
		//Desenha os números de referência de grandeza
		for (int linhaRotulo = y1 + 20, numero = grandeza*numeroDeLinhas; numero >= 0; numero-=grandeza, linhaRotulo+= espacamentoEntreNumeros) {
			String strNumero = String.format("%d", numero);
			g.drawString(strNumero, x1 - ((strNumero.length()+1)*8), linhaRotulo);
		}
		
		//Desenha Linhas as mais claras de referência 
		g.setColor(new Color(193, 198, 215));
		for (int linhaMarcacao = y1 + 20, numero = numeroDeLinhas - 1; numero >= 0; numero--, linhaMarcacao += espacamentoEntreNumeros)
			g.drawLine(x1, linhaMarcacao, x2, linhaMarcacao);
		
		//Desenha refêrencia das séries
		for(int i=0, marcacaoX = x2+25; i<grafico.getQuantidadeDeSeries(); i++,marcacaoX += 15) {
			g.setColor(colunasColor[i]);
			g.fillRect(marcacaoX, y1 , 10, 10);
			
			String nomeDaSerie = grafico.obterSerie(i).getNomeDaSerie();
			
			g.setColor(Color.BLACK);
			for(int marcacaoY = y1+20,numero = 0; numero < nomeDaSerie.length(); numero++, marcacaoY += espacamentoEntreLetras)
				g.drawString(String.format("%c",nomeDaSerie.charAt(numero) ), marcacaoX, marcacaoY);
		}
		
	}
	
	//Define as cores de forma aleatória
	private Color[] defineAsCores(int quantidadeDeSeries) {
		Color[] cores = new Color[quantidadeDeSeries];
		Random rand = new Random();
		float r = rand.nextFloat() ,
				g = rand.nextFloat(),
				b = rand.nextFloat();
		for(int i=0; i<quantidadeDeSeries; i++) {
			cores[i] = new Color(r,g,b);
			r = rand.nextFloat();
			g = rand.nextFloat();
			b = rand.nextFloat();
		}
		
		return cores;
	}
	
	private int obterGrandeza(int numeroDeLinhas) {
		double maiorValor = 0, grandezaAux, grandezas[] = {1, 5, 10, 50, 100, 250, 500, 1000};
		int grandeza = 0;
		
		//Pega o maior valor entre todos os vetores e calcula número de colunas existentes
		for(int i=0; i<grafico.getQuantidadeDeSeries();i++) {
			for(int j=0; j < grafico.obterSerie(i).getTamanhoVetorDadosColunaValor() ;j++) {
				double valor = grafico.obterSerie(i).obterDadoDaColunaValor(j);
				if(valor > maiorValor)
					maiorValor = valor;
			}
		}
		
		// Dividi o número 
		grandezaAux = maiorValor / numeroDeLinhas;
		
		for(int i=0; i < grandezas.length; i++) {
			if(grandezaAux <= grandezas[i] ) {
				grandeza = (int) grandezas[i];
				break;
			}
		}
		if(grandeza == 0) 
			do {
				grandeza+=1000;
			}while(grandezaAux > grandeza);
		
		return grandeza;
	}
	
}
