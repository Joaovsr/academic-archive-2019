package lpv.jvsr.planejamentofinanceiro.gui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

public class IgPesquisarDespesa extends JDialog {
	private JTextField itemDespesaTextField;
	private JTable tabelaDespesas;
	private int ultimaPosicaoPesquisa;
	private List<Integer> posicoesDespesas;
	private String ultimoItemPesquisa;
	
	public IgPesquisarDespesa(JTable tabelaDespesas, Component parentComponent) {
		
		if(tabelaDespesas == null)
			return;

		this.tabelaDespesas = tabelaDespesas;

		//Pesquisa Panel
		JPanel pesquisaPanel = new JPanel();
		pesquisaPanel.setBorder(new TitledBorder(null, "Pesquisa", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(pesquisaPanel, BorderLayout.NORTH);

		JLabel itemDespesaLabel = new JLabel("Item de despesa:");
		itemDespesaLabel.setDisplayedMnemonic(KeyEvent.VK_I);
		pesquisaPanel.add(itemDespesaLabel);

		itemDespesaTextField = new JTextField();
		pesquisaPanel.add(itemDespesaTextField);
		itemDespesaTextField.setColumns(20);


		//Botões Panel
		JPanel botoesPanel = new JPanel();
		FlowLayout flowLayout = (FlowLayout) botoesPanel.getLayout();
		flowLayout.setAlignment(FlowLayout.RIGHT);
		getContentPane().add(botoesPanel, BorderLayout.SOUTH);

		JButton proximoDespesaButton = new JButton("Próxima despesa");
		JButton cancelarButton = new JButton("Cancelar");

		proximoDespesaButton.setMnemonic(KeyEvent.VK_P);
		cancelarButton.setMnemonic(KeyEvent.VK_C);

		botoesPanel.add(proximoDespesaButton);
		botoesPanel.add(cancelarButton);

		//Opções Panel
		JPanel opcoesPanel = new JPanel();
		opcoesPanel.setBorder(new TitledBorder(null, "Pesquisar por", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(opcoesPanel, BorderLayout.CENTER);

		JRadioButton dataRadioButton = new JRadioButton("Data");
		JRadioButton descricaoRadioButton = new JRadioButton("Descrição");
		descricaoRadioButton.setSelected(true);
		JRadioButton valorRadioButton = new JRadioButton("Valor");

		ButtonGroup buttonGroup = new ButtonGroup();

		buttonGroup.add(dataRadioButton);
		buttonGroup.add(descricaoRadioButton);
		buttonGroup.add(valorRadioButton);

		dataRadioButton.setMnemonic(KeyEvent.VK_D);
		descricaoRadioButton.setMnemonic(KeyEvent.VK_E);
		valorRadioButton.setMnemonic(KeyEvent.VK_V);

		opcoesPanel.add(dataRadioButton);
		opcoesPanel.add(descricaoRadioButton);
		opcoesPanel.add(valorRadioButton);

		dataRadioButton.setActionCommand("data");
		descricaoRadioButton.setActionCommand("descricao");
		valorRadioButton.setActionCommand("valor");

		//Listeners
		proximoDespesaButton.addActionListener((e) -> proximaDespesa(buttonGroup.getSelection().getActionCommand()));
		cancelarButton.addActionListener((e) -> dispose());
		
		getRootPane().setDefaultButton(proximoDespesaButton);
		setTitle("Pesquisar Despesa");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setSize(382, 209);
		setLocation(parentComponent.getX()+100, parentComponent.getY()+100);
		setModal(true);
		setResizable(false);
		setVisible(true);
	}

	private void proximaDespesa(String coluna) {
		int c;
		switch (coluna) {
		case "data": c=0; break;
		case "descricao": c=1; break;
		case "valor": c=2; break;
		default: c= -1;break;
		}
		
		if(c==-1)
			return;
		
		String itemPesquisa = itemDespesaTextField.getText();
		
		if(itemPesquisa.equalsIgnoreCase(""))
			return;
		
		if(posicoesDespesas == null || !itemPesquisa.equalsIgnoreCase(ultimoItemPesquisa)) {
			
			posicoesDespesas = new ArrayList<>();
			ultimaPosicaoPesquisa = 0;
			ultimoItemPesquisa = itemPesquisa;
			
			for(int i=0; i< tabelaDespesas.getRowCount(); i++) 
				if (tabelaDespesas.getValueAt(i, c).toString().equalsIgnoreCase( itemPesquisa ))
					posicoesDespesas.add(i);
		}
		
		if(ultimaPosicaoPesquisa == posicoesDespesas.size())
			return;

		int linhaSelecionada = posicoesDespesas.get(ultimaPosicaoPesquisa);
		
		tabelaDespesas.setRowSelectionInterval(linhaSelecionada, linhaSelecionada);
	
		ultimaPosicaoPesquisa++;
		
	}
}
