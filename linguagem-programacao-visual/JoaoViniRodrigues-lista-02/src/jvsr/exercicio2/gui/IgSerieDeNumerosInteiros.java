package jvsr.exercicio2.gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.util.Iterator;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class IgSerieDeNumerosInteiros extends JFrame {

	private JPanel contentPane;
	private JTextField inputTextField;
	private JTextArea outputTextArea;
	/**
	 * Create the frame.
	 */
	public IgSerieDeNumerosInteiros() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);
		
		JPanel inputPanel = new JPanel();
		contentPane.add(inputPanel, BorderLayout.NORTH);
		JPanel outputPanel = new JPanel();
		contentPane.add(outputPanel, BorderLayout.CENTER);
		outputPanel.setLayout(new BorderLayout(0, 0));
		
		outputTextArea = new JTextArea();
		outputPanel.add(outputTextArea, BorderLayout.CENTER);
		outputTextArea.setWrapStyleWord(true);
		outputTextArea.setLineWrap(true);
		
		JLabel qtdNumerosLabel = new JLabel("Quantidade de Números:");
		qtdNumerosLabel.setFont(new Font("Arial", Font.BOLD, 11));
		inputPanel.add(qtdNumerosLabel);
		
		inputTextField = new JTextField();
		inputPanel.add(inputTextField);
		inputTextField.setColumns(10);
		
		JButton okButton = new JButton("ok");
		inputPanel.add(okButton);
		
		okButton.addActionListener((e) -> gerarSerieDeNumerosInteiros());
		
		setVisible(true);
	}
	private void gerarSerieDeNumerosInteiros() {
		Integer qtd = converterStringParaInteiro(inputTextField.getText());
		StringBuilder saida = new StringBuilder();
		if (qtd == null || qtd <= 0) 
			saida.append("Forneça um valor inteiro");
		else {
			int soma = 0;		
			for (int i=1; i<= qtd;i++) {
				saida.append(String.format("%d ", i));
				soma += i;
			}
			saida.append(String.format("\n\nA soma destes números = %d", soma));
		}

		outputTextArea.setText(saida.toString());
	}
	private Integer converterStringParaInteiro(String numeroString) {
		Integer numero;
		try {
			numero = Integer.parseInt(numeroString);
		}catch(Exception e) {
			return null;
		}
		return numero;
	}

}
