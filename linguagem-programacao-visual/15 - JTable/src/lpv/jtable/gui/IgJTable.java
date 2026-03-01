package lpv.jtable.gui;

import java.awt.BorderLayout;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class IgJTable extends JFrame{
	public IgJTable() {
		//Matriz contendo as linhas de cada coluna
		String[][] disciplinas = { {"Introdução à  Informática", "Sistemas Operacionais", "Lógica de Programação I "},    
										        {"Redes de Computadores", "Banco de Dados",  "Lógica de Programação II"},
										        {"Fundamentos de Hardware", "Análise de Sistemas",  "Programação Orientada a Objetos"},
										        {"Montagem e Manutenção de Computadores", "Progamação Web", "Linguagem de Programação Visual" }};
		
		//Nome das colunas
		String[] colunas = {"Código", "Disciplina"};
		
		//Cria o painel que apresentará um JComboBox para escolher o perido
		JPanel periodoPanel = new JPanel();
		periodoPanel.setBorder(new TitledBorder(null, "Período", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(periodoPanel, BorderLayout.NORTH);
		
		//JComboBox para escolher o periodo
		JComboBox<String> periodoComboBox = new JComboBox<>();
		periodoComboBox.setModel(new DefaultComboBoxModel<String>(new String[] {"1º Período", "2º Período", "3º Período", "4º Período"}));
		periodoPanel.add(periodoComboBox);
		
		//Cria o painel que apresentará a tabela
		JPanel disciplinasPanel = new JPanel();
		disciplinasPanel.setBorder(new TitledBorder(null, "Disciplinas do curso", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(disciplinasPanel, BorderLayout.CENTER);
		disciplinasPanel.setLayout(new BorderLayout(0, 0));
		
		//Cria a tabela
		JTable disciplinasTable = new JTable();
		
		//Define o modelo de dados da tablea com as disciplinas do período selecionado pelo usuário na caixa de combinação
		DefaultTableModel defaultTableModel = new DefaultTableModel(colunas, 5);
		disciplinasTable.setModel(defaultTableModel);
		
		//Define o tamanho das colunas
		disciplinasTable.getColumnModel().getColumn(0).setPreferredWidth(56);
		disciplinasTable.getColumnModel().getColumn(1).setPreferredWidth(275);
	
		//Adiciona a tabela ao painel
		disciplinasPanel.add(new JScrollPane(disciplinasTable), BorderLayout.CENTER);
		
		periodoComboBox.addItemListener((e) -> atualizarTabela(disciplinasTable, disciplinas[periodoComboBox.getSelectedIndex()], periodoComboBox.getSelectedIndex()));
		
		atualizarTabela(disciplinasTable, disciplinas[0], 0);
		
		setTitle("JTable Test");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 198);
		setVisible(true);
	}//construtor

	private void atualizarTabela(JTable disciplinasTable, String[] linhas, int periodo) {
		for(int i = 0; i < linhas.length; i++) {
			
			int codigo = (periodo*3+1)+i;//Gera o código
			//Insere o codigo
			disciplinasTable.setValueAt(codigo, i, 0);
			//Insere o nome da disciplina
			disciplinasTable.setValueAt(linhas[i], i, 1);
		}
	}
	
}//class IgTable
