package lpv.desktop.gui;

import java.awt.BorderLayout;

import javax.swing.JInternalFrame;
import javax.swing.JTextArea;

public class IgJInternalFrame extends JInternalFrame {
	/**
	 * Cria e define as propriedades da janela interna.
	 */
	public IgJInternalFrame(String titulo) {
		// Define o título da janela interna.
		setTitle(titulo);
		
		// Define a posição e o tamanho da janela interna.
		setBounds(100, 100, 450, 300);
		
		// Define que janela interna pode ser fechada.
		setClosable(true);
		
		// Define que janela interna pode ser redimensionada.
		setResizable(true);
		
		// Define que janela interna pode ser maximizada.
		setMaximizable(true);
		
		// Define que janela interna pode ser minimizada.
		setIconifiable(true);
		
		// Cria a área de texto.
		JTextArea textArea = new JTextArea();
		
		// Colocoa a área de texto na janela interna.
		getContentPane().add(textArea, BorderLayout.CENTER);
	} // construtor
} // class IgJInternalFrame