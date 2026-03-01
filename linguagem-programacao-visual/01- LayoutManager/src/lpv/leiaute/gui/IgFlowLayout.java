package lpv.leiaute.gui;

import javax.swing.JFrame;
import java.awt.FlowLayout;
import javax.swing.JButton;

/**
 * @author Prof. Márlon Oliveira da Silva
 */
public class IgFlowLayout extends JFrame {

/**
	 * Cria e exibe a GUI.
	 */
	public IgFlowLayout() {
		// Define o texto da barra de título da janela.
		setTitle("FlowLayout");
		
		// Define a posição e o tamanho da janela.
		setBounds(100, 100, 400, 86);
		
		// Define que o programa deve ser finalizado quando o botão Fechar da janela for clicado. 
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Define o gerenciador de leiaute da janela como FlowLayout. 
		getContentPane().setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

		// Cria os botões e adiciona ao painel de conteúdo, o contêiner, da janela usando a organização definida pelo FlowLayout.
		JButton bomDiaButton = new JButton("Bom dia");
		getContentPane().add(bomDiaButton);
		
		JButton boaTardeButton = new JButton("Boa tarde");
		getContentPane().add(boaTardeButton);
		
		JButton boaNoiteButton = new JButton("Boa noite");
		getContentPane().add(boaNoiteButton);
		
		// Define a janela como não-redimensionável.
		setResizable(false);

		// Exibe a janela.
		setVisible(true);
	} // construtor
} // class IgFlowLayout