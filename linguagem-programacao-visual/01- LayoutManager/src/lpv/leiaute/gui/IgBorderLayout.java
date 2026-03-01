package lpv.leiaute.gui;

import javax.swing.JFrame;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Container;

import javax.swing.JTextArea;
import javax.swing.JButton;

/**
 * @author Prof. Márlon Oliveira da Silva
 */
public class IgBorderLayout extends JFrame {
	private JTextField norteTextField;
	private JTextField sulTextField;

	/**
	 * Cria e exibe a GUI.
	 */
	public IgBorderLayout() {
		setTitle("BorderLayout");
		setBounds(100, 100, 283, 193);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		
		// Obtém o contêiner da janela.
		final Container container = getContentPane();
		
		// Cria a caixa de texto e adiciona na região norte do gerenciador de leiaute BorderLayout, ou seja, no norte da  janela.
		norteTextField = new JTextField();
		container.add(norteTextField, BorderLayout.NORTH);
		
		// Define o número de colunas da caixa de texto.
		norteTextField.setColumns(10);
		
		// Cria o botão e adiciona na região oeste do gerenciador de leiaute BorderLayout.
		JButton oesteButton = new JButton("Oeste");
		container.add(oesteButton, BorderLayout.WEST);
		
		// Cria a caixa de texto e adiciona na região sul do gerenciador de leiaute BorderLayout.
		sulTextField = new JTextField();
		container.add(sulTextField, BorderLayout.SOUTH);
		
		// Define o número de colunas da caixa de texto.
		sulTextField.setColumns(10);
		
		// Cria o botão e adiciona na região leste do gerenciador de leiaute BorderLayout.
		JButton lesteButton = new JButton("Leste");
		container.add(lesteButton, BorderLayout.EAST);
		
		// Cria a área de texto e adiciona na região central do gerenciador de leiaute BorderLayout.
		JTextArea textArea = new JTextArea();
		container.add(textArea, BorderLayout.CENTER);
		
		setVisible(true);
	} // construtor
} // class IgBorderLayout 