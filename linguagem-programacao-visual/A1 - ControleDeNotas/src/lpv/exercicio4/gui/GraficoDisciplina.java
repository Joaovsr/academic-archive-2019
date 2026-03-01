package lpv.exercicio4.gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.JPanel;

import lpv.exercicio4.Disciplina;

public class GraficoDisciplina extends JPanel{
	private Disciplina disciplina;
	
	public GraficoDisciplina(Disciplina disciplina) {
		this.disciplina = disciplina;
	}

	@Override
	protected void paintComponent(Graphics g) {
		Color colunasColor[]  = {Color.RED, Color.GREEN, Color.BLUE};
		int x1 = 40, x2=500, y1=40, y2=380, largura=70, espacamentoEntreNumeros = 32, espacamentoEntreColunas = 130, posicaoX = 14;
		
		super.paintComponent(g);
		
		g.drawLine(x1, y1, x1, y2);

		g.drawLine(x1, y2, x2, y2);
		
		g.setFont(new Font(Font.DIALOG, Font.BOLD, 12));
		
		for (int linhaMarcacao = y1 + 10, numero = 10; numero >= 1; numero--, linhaMarcacao += espacamentoEntreNumeros)
			g.drawLine(x1 - 2, linhaMarcacao, x1, linhaMarcacao);
		
		g.drawString("10", x1 - (posicaoX + 5), y1+10);
		for (int linhaRotulo = x1 + 2, numero = 9; numero >= 0; numero--, linhaRotulo+= espacamentoEntreNumeros)
			g.drawString(String.format("%d", numero), x1 - posicaoX, y1 + linhaRotulo);
		
		for (int prova = 0, colunaNome = 100; prova < colunasColor.length; prova++, colunaNome += espacamentoEntreColunas)
			g.drawString(disciplina.obterNomeAvaliacao(prova), colunaNome, y2 + 15);
		
		for (int coluna = 0, posicaoXColuna = 90; coluna < colunasColor.length; coluna++, posicaoXColuna += 130) {
			g.setColor(colunasColor[coluna]);
			
			Float nota =  disciplina.obterNota(coluna);
			int altura =  (int)(nota != null ? nota : 0) * espacamentoEntreNumeros;
			
			g.fillRect(posicaoXColuna, y2 - altura, largura, (altura != 0) ? altura : -2);
		}
		
	}
	
}