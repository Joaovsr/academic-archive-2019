package lvp.keyboard.gui;

import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JTextArea;

public class IgKeyboardEventHandling extends JFrame implements KeyListener{
	private String linha1 ="", linha2 ="";
	private JTextArea areaTexto;
	
	public IgKeyboardEventHandling() {
		super("Eventos de Teclado");
		
		areaTexto = new JTextArea();
		areaTexto.setText("Presione qualquer tecla...");
		add(areaTexto);
		
		areaTexto.addKeyListener(this);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationByPlatform(true);
		setResizable(true);
		setSize(350,150);
		setVisible(true);
	}

	@Override
	public void keyTyped(KeyEvent e) {
		linha2 = "Key Typed: " + e.getKeyChar();
		writeTextArea(e);
	}

	@Override
	public void keyPressed(KeyEvent e) {
		linha1 = "Key Pressed: " + KeyEvent.getKeyText(e.getKeyCode());
		
		if ( e.isActionKey() ) linha2 = "" ;
		
		writeTextArea(e);
	}

	@Override
	public void keyReleased(KeyEvent e) {
		linha1 = "Key Released: " + KeyEvent.getKeyText(e.getKeyCode());
		
		writeTextArea(e);		
	}
	
	private void writeTextArea(KeyEvent e) {
		String linha3, linha4;
		
		linha3 = "Esta tecla " + (e.isActionKey() ? "" : "não") + "é uma tecla de ação";
		
		String nomeTecla = InputEvent.getModifiersExText(e.getModifiersEx());
		
		linha4 = "Teclas modificadoras pressionadas: " + (nomeTecla.equals("")? "nenhuma": nomeTecla);
		
		areaTexto.setText(linha1 + "\n" + linha2 + "\n" + linha3 + "\n" + linha4);
	}
}
