package jvsr.exercicio2.gui;

import static javax.swing.JOptionPane.INFORMATION_MESSAGE;
import static javax.swing.JOptionPane.ERROR_MESSAGE;
import static javax.swing.JOptionPane.showMessageDialog;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import jvsr.exercicio1.Signo;

public class IgExibirSigno extends JFrame {
	private JTextField signoTextField;

	/**
	 * Create the GUI.
	 */
	public IgExibirSigno() {
		//Matriz contendo as linhas de cada coluna
		String[][] tabelaSignos = new Signo().obterTabelaSignos();

		//Nome das colunas
		String[] colunas = {"Signo", "Período"};

		//Cria o painel que apresentará um JComboBox para escolher o perido
		JPanel descubraSeuSignoPanel = new JPanel();
		descubraSeuSignoPanel.setBorder(new TitledBorder(null, "Descubra seu signo", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(descubraSeuSignoPanel, BorderLayout.NORTH);
		
		JLabel signoLabel = new JLabel("Data de Nascimento:");
		descubraSeuSignoPanel.add(signoLabel);
		
		signoTextField = new JTextField();
		descubraSeuSignoPanel.add(signoTextField);
		signoTextField.setColumns(15);
		
		JButton consultarSignoButton = new JButton("Descobrir");
		descubraSeuSignoPanel.add(consultarSignoButton);
		consultarSignoButton.addActionListener((e) -> exibirResultadoSigno( signoTextField.getText() ));

		//Cria o painel que apresentará a tabela
		JPanel signosPanel = new JPanel();
		signosPanel.setBorder(new TitledBorder(null, "Tabela de signos", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(signosPanel, BorderLayout.CENTER);
		signosPanel.setLayout(new BorderLayout(0, 0));

		//Cria a tabela
		JTable signosTable = new JTable();

		//Define o modelo de dados da tablea com as disciplinas do período selecionado pelo usuário na caixa de combinação
		DefaultTableModel defaultTableModel = new DefaultTableModel(colunas, 12);
		signosTable.setModel(defaultTableModel);

		//Define o tamanho das colunas
		signosTable.getColumnModel().getColumn(0).setPreferredWidth(56);
		signosTable.getColumnModel().getColumn(1).setPreferredWidth(275);

		//Adiciona a tabela ao painel
		signosPanel.add(new JScrollPane(signosTable), BorderLayout.CENTER);

		atualizarTabela(signosTable, tabelaSignos);

		setTitle("Signo");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 357);
		setVisible(true);
	}//construtor

	private void exibirResultadoSigno(String data) {
		String signo = new Signo().obterSigno(data);
		if(signo==null) 
			showMessageDialog(this, "Desculpe, forneça uma data válida no formato dd/mm/aaaa.", "Exibir Signo", ERROR_MESSAGE);
		else
			showMessageDialog(this, String.format("Seu signo é:\n%s", signo), "Exibir Signo", INFORMATION_MESSAGE);
	}

	private void atualizarTabela(JTable signosTable, String[][] tabelaSignos) {
		
		for(int i = 0; i < tabelaSignos.length; i++) {
			//Insere o periodo
			signosTable.setValueAt(tabelaSignos[i][1], i, 0);
			//Insere o signo
			signosTable.setValueAt(tabelaSignos[i][0], i, 1);
		}
	}
}

