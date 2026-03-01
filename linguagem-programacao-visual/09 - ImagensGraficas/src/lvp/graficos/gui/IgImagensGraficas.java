package lvp.graficos.gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Polygon;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JColorChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class IgImagensGraficas extends JFrame {
	private Color corPoligono = Color.BLUE;
	
	public IgImagensGraficas() {
		super ("Imagens Gráficas");
		
		JLabel msgLabel = new JLabel("Clique aqui para selecionar uma cor para o triângulo");
		
		JPanel barraStatusPanel = new JPanel();
		barraStatusPanel.setBackground(Color.BLUE);
		
		msgLabel.setForeground(Color.WHITE);
		msgLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
		
		barraStatusPanel.add(msgLabel);
		
		ContextoGrafico contextoGrafico = new ContextoGrafico();
		add(contextoGrafico);
		
		contextoGrafico.addMouseListener(
			new MouseAdapter() {
				@Override
				public void mouseReleased(MouseEvent e) {
					Color tempColor = corPoligono;
					corPoligono = JColorChooser.showDialog(IgImagensGraficas.this, "Selecione uma cor", corPoligono);
					if (corPoligono == null)
						corPoligono = tempColor;
					else
						repaint();
				}
			}
		);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationByPlatform(true);
		setResizable(false);
		setSize(720,620);
		setVisible(true);
		
	}
	
	private class ContextoGrafico extends JPanel{
		@Override
		protected void paintComponent(Graphics g) {
			int x = 15, y = 20, yLado = 100,  yRetangulo = 40, larguraRetangulo = 50, comprimentoRetangulo = 150, ladoQuadrado = 100, yCirculo = 210, yArco = 320, 
					xLinha = 495, verticex12 = 170, verticex13 = 350, verticex21 = 360, verticex22 = 530,  verticex23 = 695, verticey11 = 550, verticey12 = 450;
			
			super.paintComponent(g);
			
			g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
			
			g.setColor(Color.BLUE);
			g.drawString("Contexto Gráfico do Painel", x, y);
			
			for (int lin = 8; lin <= 13; lin++ ) {
				g.setColor((lin%2 == 0) ? Color.BLUE : Color.RED );
				g.drawLine(x, y+lin, xLinha, y+lin);
			}
			//Desenha retângulos
			g.setColor(Color.RED);
			g.drawRect(x, yRetangulo, comprimentoRetangulo, larguraRetangulo);
			g.fillRect(2 * x + comprimentoRetangulo, yRetangulo, comprimentoRetangulo, larguraRetangulo);
			g.setColor(new Color(180,0,0));
			g.fill3DRect(3*x+2*comprimentoRetangulo, yRetangulo, comprimentoRetangulo, larguraRetangulo, true);
			
			//Desenha Quadrados
			g.setColor(Color.GREEN);
			g.drawRect(x, yLado, ladoQuadrado, ladoQuadrado);
			g.fillRect(2*x+ ladoQuadrado, yLado, ladoQuadrado, ladoQuadrado);
			g.setColor(new Color(0,64,0));
			g.fill3DRect(3 * x + 2 * ladoQuadrado, yLado, ladoQuadrado, ladoQuadrado, false);
			
			//Desenha Circulos 
			g.setColor(Color.YELLOW);
			g.drawOval(x, yCirculo, ladoQuadrado, ladoQuadrado);
			g.fillOval(2*x+ladoQuadrado, yCirculo, ladoQuadrado, ladoQuadrado);
			
			//Desenha Quadrados com a cor cinza claro
			g.setColor(Color.LIGHT_GRAY);
			g.drawRect(x, yArco, ladoQuadrado, ladoQuadrado);
			g.drawRect(2*x+ladoQuadrado, yArco, ladoQuadrado, ladoQuadrado);
			g.drawRect(3*x+2*ladoQuadrado, yArco, ladoQuadrado, ladoQuadrado);
			
			//Desenha arcos pretos
			g.setColor(Color.BLACK);
			g.fillArc(x, yArco, ladoQuadrado, ladoQuadrado, 0, 90);
			g.fillArc(2*x+ladoQuadrado, yArco, ladoQuadrado, ladoQuadrado, 0, 180);
			g.fillArc(3*x+2*ladoQuadrado, yArco, ladoQuadrado, ladoQuadrado, 0, -270);
			
			//Desenha triângulo
			int x1[] = {x, verticex12, verticex13}, y1[] = {verticey11, verticey12, verticey11}, x2[] = {verticex21, verticex22, verticex23};
			g.setColor(corPoligono);
			g.drawPolygon(x1,y1,3);
			Polygon triangulo = new Polygon(x2,y1,3);
			g.fillPolygon(triangulo);
			
		}
	}
}
