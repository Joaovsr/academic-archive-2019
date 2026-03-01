package lpv.jvsr.planejamentofinanceiro.gui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.util.List;

import javax.swing.AbstractListModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;

import lpv.jvsr.planejamentofinanceiro.modelo.Orcamento;

public class IgAbrirOrcamento extends JDialog {
	
	public IgAbrirOrcamento(JList<String> orcamento, List<Orcamento> opcoesOrcamento, Component parentComponent) {
		
		String opcoes[] = new String[opcoesOrcamento.size()];
		for(int i=0; i<opcoes.length; i++)
			opcoes[i] = opcoesOrcamento.get(i).getTitulo();
			
		
		JPanel contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		contentPane.add(scrollPane);
		
		orcamento.setVisibleRowCount(5);
		scrollPane.setViewportView(orcamento);
		
		orcamento.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		orcamento.setModel(new AbstractListModel<String>() {
			@Override
			public int getSize() {
				return opcoes.length;
			}

			@Override
			public String getElementAt(int index) {
				return opcoes[index];
			}
		
		});
		
		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.SOUTH);
		
		JButton selecionarButton = new JButton("Selecionar");
		JButton cancelarButton = new JButton("Cancelar");

		panel.add(selecionarButton);
		panel.add(cancelarButton);
		
		selecionarButton.addActionListener((e) ->{
			if(orcamento.getSelectedIndex() != -1)
				dispose();
		});
		
		cancelarButton.addActionListener((e)-> {
			orcamento.setSelectedIndex(ABORT);
			dispose();
		});
		
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setTitle("Abrir Orcamento");
		setModal(true);
		setSize(210, 225);
		setLocation(parentComponent.getX()+10, parentComponent.getY()+10);
		setResizable(false);
		setModal(true);
		setVisible(true);
	}
	
}//class IgAbrirOrcamento
