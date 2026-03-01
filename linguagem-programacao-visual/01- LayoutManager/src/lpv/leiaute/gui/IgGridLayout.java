package lpv.leiaute.gui;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;

/**
 * @author Prof. Márlon Oliveira da Silva
 */
public class IgGridLayout extends JFrame {

	/**
	 * Cria e exibe a GUI.
	 */
	public IgGridLayout() {
		setTitle("GridLayout");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 281, 198);
		setResizable(false);
		getContentPane().setLayout(new GridLayout(3, 2, 0, 0));
		
		JButton umButton = new JButton("Um");
		getContentPane().add(umButton);
		
		JButton doisButton = new JButton("Dois");
		getContentPane().add(doisButton);
		
		JButton tresButton = new JButton("Três");
		getContentPane().add(tresButton);
		
		JButton quatroButton = new JButton("Quatro");
		getContentPane().add(quatroButton);
		
		JButton cincoButton = new JButton("Cinco");
		getContentPane().add(cincoButton);
		
		JButton seisButton = new JButton("Seis");
		getContentPane().add(seisButton);
		
		setVisible(true);
	} // construtor

} // class IgGridLayout 