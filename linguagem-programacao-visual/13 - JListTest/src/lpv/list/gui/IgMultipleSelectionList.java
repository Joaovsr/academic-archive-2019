package lpv.list.gui;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

public class IgMultipleSelectionList extends JFrame{
	
	private DefaultListModel<String> coresDisponiveisDefaultListModel, coresSelecionadasDefaultListModel;
	private JList<String> coresDisponiveisList, coresSelecionadasList;
	
	public IgMultipleSelectionList() {
		String[] colors = new String[] {"Amarelo", "Azul", "Branco", "Laranja", "Preto", "Verde", "Vermelho"};

		JPanel contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		//Cria as caixas de listagem.
		coresDisponiveisList = new JList<>();
		coresSelecionadasList = new JList<>();

		//Define a borda das caixas.
		coresDisponiveisList.setBorder(new LineBorder(new Color(0, 0, 0)));
		coresSelecionadasList.setBorder(new LineBorder(new Color(0, 0, 0)));

		//Desine a posição e tamanho das caixas.
		coresDisponiveisList.setBounds(26, 23, 79, 126);
		coresSelecionadasList.setBounds(270, 23, 79, 126);

		//define o número de linhas vísiveis da caixa de listagem.
		coresDisponiveisList.setVisibleRowCount(5);
		coresSelecionadasList.setVisibleRowCount(5);
		
		//Adiciona as caixas de listagem ao painel
		contentPane.add(coresDisponiveisList);
		contentPane.add(coresSelecionadasList);
		
		coresDisponiveisList.setSelectedIndex(0);
		
		coresDisponiveisDefaultListModel = new DefaultListModel<String>();
		coresSelecionadasDefaultListModel = new DefaultListModel<String>();
		
		coresDisponiveisList.setModel(coresDisponiveisDefaultListModel);
		coresSelecionadasList.setModel(coresSelecionadasDefaultListModel);

		//Adciona as cores a caixa de listagem
		coresDisponiveisDefaultListModel.addAll(Arrays.asList(colors));
		
		//Define os botões
		JButton adicionarButton = new JButton("Adicionar >>");
		JButton removerButton = new JButton("<< Remover");

		adicionarButton.setBounds(130, 39, 105, 26);
		removerButton.setBounds(130, 82, 105, 26);

		contentPane.add(adicionarButton);
		contentPane.add(removerButton);
		
		adicionarButton.addActionListener((e) -> adicionarCores());
		removerButton.addActionListener((e) -> removerCores());

		//Define os rótulos
		JLabel coresDisponiveisLabel = new JLabel("Cores disponíneis:");
		JLabel coresSelecionadasLabel = new JLabel("Cores Selecionadas:");

		coresDisponiveisLabel.setBounds(26, 0, 105, 16);
		coresSelecionadasLabel.setBounds(270, 0, 120, 16);
		
		contentPane.add(coresDisponiveisLabel);
		contentPane.add(coresSelecionadasLabel);
		
		setTitle("JList test");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 418, 216);
		setVisible(true);
	}//Contrutor
	
	
	//Adiciona cores em cores Selecionadas e remove de cores disponiveis
	private void adicionarCores() {
		moverCores(coresDisponiveisDefaultListModel, coresSelecionadasDefaultListModel, coresDisponiveisList.getSelectedValuesList());
	}
	
	//Remove as cores na caixa de listagem  coresSelecionadasList e adiciona em coresDisponiveisList
	private void removerCores() {
		moverCores(coresSelecionadasDefaultListModel, coresDisponiveisDefaultListModel, coresSelecionadasList.getSelectedValuesList());
	}
	
	/***
	 * Move elementos
	 * @param origem
	 * @param destino
	 * @param origemSelectedValuesList cores selecionadas em ListaA
	 */
	private void moverCores(DefaultListModel<String> origem, DefaultListModel<String> destino, List<String> origemSelectedValuesList) {
		//Cria uma lista classicada com as cores da lista origem e com todas as cores atuais de lista destino
		List<String> colorList = sort(origemSelectedValuesList, destino.elements());
		
		//Atualiza a listaB
		destino.removeAllElements();
		destino.addAll(colorList);
		
		//Remove os elementos selecionados
		for(String cor : origemSelectedValuesList)
			origem.removeElement(cor);
	}
	
	/***
	 * Insere as string da lista e da enumeração em uma lista classificada em ordem crescente
	 * @return um List contendo os elementos de list e enumeration
	 */
	List<String> sort(List<String> list, Enumeration<String> enumeration){
		//Cria a contendo os lementos de list
		List<String> elementList = new ArrayList<String>(list);
		
		//Adiciona os elementos da enumeração de list
		while(enumeration.hasMoreElements())
			elementList.add(enumeration.nextElement());
		
		//Atualiza o modelo de dados em ordem alfabética
		Collections.sort(elementList);
		
		return elementList;
	}
}
