package lpv.checkbox.gui;

import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JCheckBox;
import javax.swing.SwingConstants;

public class IgCheckBox extends JFrame {
	private JTextField txtObserveOEstilo;
	private JCheckBox italicoCheckBox;
	private JCheckBox negritoCheckBox;
	
	public IgCheckBox() {
		JPanel contentPane = new JPanel();	
		setContentPane(contentPane);
		contentPane.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		txtObserveOEstilo = new JTextField();
		txtObserveOEstilo.setHorizontalAlignment(SwingConstants.CENTER);
		txtObserveOEstilo.setText("Observe o estilo do texto mudar.");
		contentPane.add(txtObserveOEstilo);
		txtObserveOEstilo.setColumns(25);
		
		italicoCheckBox = new JCheckBox("Itálico");
		contentPane.add(italicoCheckBox);
		italicoCheckBox.addItemListener((e) -> mudarEstilo());
		
		negritoCheckBox = new JCheckBox("Negrito");
		contentPane.add(negritoCheckBox);
		negritoCheckBox.addItemListener((e) -> mudarEstilo());
		
		setTitle("JCheckBox Test");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 284, 106);
		setVisible(true);
	}//Construtor

	private void mudarEstilo() {
		int estilo = Font.PLAIN;
		
		if (italicoCheckBox.isSelected())
			estilo = Font.ITALIC;
		
		if(negritoCheckBox.isSelected())
			estilo += Font.BOLD;
		
		txtObserveOEstilo.setFont(new Font(Font.DIALOG, estilo, 12));
	}
	
}//class IgCheckBox
