package lpv.spinner.gui;

import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.util.Calendar;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerListModel;
import javax.swing.SpinnerNumberModel;

import net.miginfocom.swing.MigLayout;

public class IgJSpinner extends JFrame {

	/**
	 * Cria e exibe a GUI.
	 */
	public IgJSpinner() {
		// Define o leiaute da janela usando o gerenciador de leiaute MigLayout. 
		getContentPane().setLayout(new MigLayout("", "[][][grow]", "[][][][]"));
		
		// Cria os rótulos.
		JLabel numeroLabel = new JLabel("Número:");
		JLabel dataLabel = new JLabel("Data:");
		JLabel diaSemanaLabel = new JLabel("Dia da semana:");
		
		// Adiciona os rótulos em uma célula da matriz de componentes do MigLayout.
		getContentPane().add(numeroLabel, "cell 0 0");
		getContentPane().add(dataLabel, "cell 0 1");
		getContentPane().add(diaSemanaLabel, "cell 0 2");
		
		// Cria as caixas de texto.
		JTextField numeroTextField = new JTextField();
		JTextField dataTextField = new JTextField();
		JTextField diaSemanaTextField = new JTextField();

		// Torna as caixas de texto não editáveis.
		numeroTextField.setEditable(false);
		dataTextField.setEditable(false);
		diaSemanaTextField.setEditable(false);

		// Adiciona as caixas de texto em uma célula da matriz de componentes do MigLayout.
		getContentPane().add(numeroTextField, "cell 2 0,alignx left");
		getContentPane().add(dataTextField, "cell 2 1,growx");
		getContentPane().add(diaSemanaTextField, "cell 2 2,alignx left");
		
		// Define o número de colunas da caixa de texto.
		diaSemanaTextField.setColumns(10);
		numeroTextField.setColumns(5);
		dataTextField.setColumns(10);
		
		// Cria os spinner.
		JSpinner numeroSpinner = new JSpinner();
		JSpinner dataSpinner = new JSpinner();
		JSpinner diaSemanaSpinner = new JSpinner();
		
		// Define o valor atual, o número mínimo, máximo e o incremento ou decremento do objeto JSpinner. 
		numeroSpinner.setModel(new SpinnerNumberModel(12, 8, 100, 2));
		
		// Define o tamanho o spinner. 
		numeroSpinner.setPreferredSize(new Dimension(40, 20));
		
		// Adiciona os spinners em uma célula da matriz de componentes do MigLayout.
		getContentPane().add(numeroSpinner, "cell 1 0");
		getContentPane().add(dataSpinner, "cell 1 1");
		getContentPane().add(diaSemanaSpinner, "cell 1 2");
		
		// Define o modelo de dados  dos spinners.
		dataSpinner.setModel(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_YEAR));
		diaSemanaSpinner.setModel(new SpinnerListModel(new String[] {"segunda-feira", "terça-feira", "quarta-feira", "quinta-feira", "sexta-feira", "s\u00E1bado", "domingo"}));
		
		// Define a data no formato DD/MM/AAAA para exibição o spinner.
		dataSpinner.setEditor(new JSpinner.DateEditor(dataSpinner, "dd/MM/yyyy"));

		// Define a data no formato <diaSemana>, <diaMês> de <mês> de <ano>. 
		final String DATA_FORMATADA = "%1$tA, %1$te de %1$tB de %1$tY";
		
		// Define o valor inicial da caixa de texto.
		numeroTextField.setText("12");
		dataTextField.setText(String.format(DATA_FORMATADA, dataSpinner.getValue()));
		diaSemanaTextField.setText("segunda-feira");

		// Atualiza as caixas de texto sempre que os spinners são alterados pelo usuário.
		numeroSpinner.addChangeListener( (e) -> numeroTextField.setText(numeroSpinner.getValue().toString()) );
		dataSpinner.addChangeListener( (e) ->  dataTextField.setText(String.format(DATA_FORMATADA, dataSpinner.getValue())) );
		diaSemanaSpinner.addChangeListener( (e) -> diaSemanaTextField.setText(diaSemanaSpinner.getValue().toString()) );
		
		// Cria o botão e define sua letra mnemônica.
		JButton fecharButton = new JButton("Fechar");
		fecharButton.setMnemonic(KeyEvent.VK_F);
		
		// Finaliza o programa quando o botão Fechar for clicado.
		fecharButton.addActionListener( (e) -> System.exit(0) );
		
		// Adiciona o botão em uma célula da matriz de componentes do MigLayout.
		getContentPane().add(fecharButton, "cell 2 3,alignx right");
		
		setTitle("JSpinner Test");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 443, 154);
		setVisible(true);
	} // construtor

} // class IgJSpinner 