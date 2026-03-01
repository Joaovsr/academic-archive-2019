package lpv.radioButton.gui;

import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class IgRadioButton extends JFrame {
	private JTextField txtObserveOEstilo;
	
	public IgRadioButton() {
		JPanel contentPane = new JPanel();	
		setContentPane(contentPane);
		contentPane.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		txtObserveOEstilo = new JTextField();
		txtObserveOEstilo.setHorizontalAlignment(SwingConstants.CENTER);
		txtObserveOEstilo.setText("Observe o estilo do texto mudar.");
		contentPane.add(txtObserveOEstilo);
		txtObserveOEstilo.setColumns(30);
		
		JRadioButton regularRadioButton = new JRadioButton("Regular");
		JRadioButton italicoRadioButton = new JRadioButton("Itálico");
		JRadioButton negritoRadioButton = new JRadioButton("Negrito");
		JRadioButton italicoNegritoRadioButton = new JRadioButton("Itálico/Negrito");
		
		ButtonGroup buttonGroup = new ButtonGroup();

		buttonGroup.add(regularRadioButton);
		buttonGroup.add(italicoRadioButton);
		buttonGroup.add(negritoRadioButton);
		buttonGroup.add(italicoNegritoRadioButton);

		regularRadioButton.setSelected(true);
		
		contentPane.add(regularRadioButton);
		contentPane.add(italicoRadioButton);
		contentPane.add(negritoRadioButton);
		contentPane.add(italicoNegritoRadioButton);

		regularRadioButton.addItemListener((e) -> mudarEstilo(Font.PLAIN));
		italicoRadioButton.addItemListener((e) -> mudarEstilo(Font.ITALIC));
		negritoRadioButton.addItemListener((e) -> mudarEstilo(Font.BOLD));
		italicoNegritoRadioButton.addItemListener((e) -> mudarEstilo(Font.ITALIC + Font.BOLD));

		setTitle("JRadioButton Test");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 364, 106);
		setVisible(true);
	}//Construtor

	private void mudarEstilo(int estilo) {
		txtObserveOEstilo.setFont(new Font(Font.DIALOG, estilo, 12));
	}
	
}//class IgCheckBox
