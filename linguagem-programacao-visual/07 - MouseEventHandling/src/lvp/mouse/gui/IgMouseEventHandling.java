package lvp.mouse.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class IgMouseEventHandling extends JFrame implements MouseListener, MouseMotionListener, MouseWheelListener {
	private JPanel painel;
	private JLabel barraStatusLabel, tituloLabel;

	public IgMouseEventHandling() {
		super("Tratamento de Eventos de Mouse");
		painel = new JPanel();
		painel.setBackground(Color.BLUE);
		add(painel);
		
		barraStatusLabel = new JLabel();
		tituloLabel = new JLabel("Eventos de Mouse");
		add(tituloLabel, BorderLayout.NORTH);
		add(barraStatusLabel, BorderLayout.SOUTH);
		
		tituloLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
		
		painel.addMouseListener(this);
		painel.addMouseMotionListener(this);
		painel.addMouseWheelListener(this);
		
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationByPlatform(true);
		setResizable(false);
		setSize(640,480);
		setVisible(true);
	}
	
	public void mouseDragged(MouseEvent e) {
		barraStatusLabel.setText(String.format(" Drag-and-Drop [%d, %d]", e.getX(), e.getY()));
	}

	public void mouseMoved(MouseEvent e) {
		barraStatusLabel.setText(String.format(" Mouse Moved [%d, %d]", e.getX(), e.getY()));
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		changePainelColor();
		barraStatusLabel.setText(String.format(" Mouse Cliked [%d, %d] Botão %s", e.getX(), e.getY(), identificaBotaoMouse(e.getButton())));
	}

	@Override
	public void mousePressed(MouseEvent e) {
		changePainelColor();
		barraStatusLabel.setText(String.format(" Mouse Pressed [%d, %d]", e.getX(), e.getY()));		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		changePainelColor();
		barraStatusLabel.setText(String.format(" Mouse Released [%d, %d]", e.getX(), e.getY()));		
	}


	@Override
	public void mouseEntered(MouseEvent e) {
		changePainelColor();
		barraStatusLabel.setText(" Mouse Entered");
	}

	@Override
	public void mouseExited(MouseEvent e) {
		painel.setBackground(Color.WHITE);
		barraStatusLabel.setText(" Mouse Exited");
	}
	

	@Override
	public void mouseWheelMoved(MouseWheelEvent e) {
		barraStatusLabel.setText(String.format(" Mouse Wheel Moved [%d, %d] Rolagem: %s", e.getX(), e.getY(), 
				e.getScrollType() == MouseWheelEvent.WHEEL_UNIT_SCROLL ? "unidade" : "bloco"));
	}
	
	private String identificaBotaoMouse(int botao) {
		switch (botao) {
		case MouseEvent.BUTTON1: return "Esquerdo";	
		case MouseEvent.BUTTON2: return "Central";			
		case MouseEvent.BUTTON3: return "Direito";		
		default:
			return String.format("botão %d", botao);
		}
	}
	private void changePainelColor() {
		Random random = new Random();
		painel.setBackground(new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256)));
	}

}
