package lpv.tabbedpane.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.border.EmptyBorder;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;

public class IgSobre extends JDialog {

	public IgSobre(IgJTabbedPane igJTabbedPane) {
		getContentPane().setLayout(new BorderLayout());
		JPanel contentPanel = new JPanel();
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));

		JPanel sobrePanel = new JPanel(), creditosPanel = new JPanel();
		
		// Cria um painel com abas na parte superior do painel. 
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);

		// Adiciona um painel para cada aba do JTabbedPane, incluindo o nome e a dica da aba.  
		tabbedPane.addTab("Sobre", null, sobrePanel, "Versão e copyright do programa");
		tabbedPane.addTab("Créditos", null, creditosPanel, "Autoria do programa" );
		
		sobrePanel.setLayout(new MigLayout("", "[][]", "[][][]"));
		creditosPanel.setLayout(new MigLayout("", "[][]", "[][][]"));
		
		JLabel iconeLabel = new JLabel("");
		iconeLabel.setIcon(new ImageIcon(IgSobre.class.getResource("/lpv/tabbedpane/gui/image/texteditor2.png")));
		sobrePanel.add(iconeLabel, "cell 0 0");
		
		JLabel nomeProgramaLabel = new JLabel("Mensagem de Texto");
		nomeProgramaLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		sobrePanel.add(nomeProgramaLabel, "cell 1 0");
		
		JLabel versaoLabel = new JLabel("Versão 0.1");
		versaoLabel.setFont(new Font("Dialog", Font.PLAIN, 12));
		sobrePanel.add(versaoLabel, "cell 1 1");
		
		JLabel copyrightLabel = new JLabel("Copyright (c) 2022 IF Sudeste MG - Campus Barbacena");
		copyrightLabel.setFont(new Font("Dialog", Font.PLAIN, 12));
		sobrePanel.add(copyrightLabel, "cell 1 2");
		
		JLabel equipeLabel = new JLabel("Equipe");
		equipeLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		creditosPanel.add(equipeLabel, "cell 0 0");
		
		JLabel autorLabel = new JLabel("Prof. Márlon Oliveira da Silva");
		autorLabel.setFont(new Font("Dialog", Font.PLAIN, 12));
		creditosPanel.add(autorLabel, "cell 0 1");
		
		JLabel turmaLabel = new JLabel("Técnico em Informática - 4º Período");
		turmaLabel.setFont(new Font("Dialog", Font.PLAIN, 12));
		creditosPanel.add(turmaLabel, "cell 0 2");

		// Adiciona o painel com abas na janela. 
		contentPanel.add(tabbedPane);

		JPanel buttonPane = new JPanel();
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		JButton okButton = new JButton("OK");
		buttonPane.add(okButton);
		
		// Fecha a caixa de diálogo e libera a memória alocada pra ela.
		okButton.addActionListener( (e) ->  IgSobre.this.dispose() );

		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setTitle("Sobre Mensagem de Texto");
		
		// Define o tamanho da caixa de diálogo.
		setSize(414, 212);
		
		// Define a posição da caixa de diálogo em relação a janela principal do programa. 
		setLocationRelativeTo(igJTabbedPane);
		
		setResizable(false);
		setVisible(true);
	} // construtor
} // class IgSobre 
