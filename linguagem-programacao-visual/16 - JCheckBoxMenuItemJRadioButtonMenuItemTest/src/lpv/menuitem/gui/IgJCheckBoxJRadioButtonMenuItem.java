package lpv.menuitem.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.swing.ButtonGroup;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.LineBorder; 

import static javax.swing.JOptionPane.*;

public class IgJCheckBoxJRadioButtonMenuItem extends JFrame {
	private JPanel barraStatusPanel;
	private JCheckBoxMenuItem exibirBarraStatusCheckBoxMenuItem;
	private UIManager.LookAndFeelInfo lookAndFeelInfo[];
	
	/**
	 * Cria e exibe a GUI.
	 */
	public IgJCheckBoxJRadioButtonMenuItem() {
		// Obtém os look-and-feel disponíveis no ambiente de execução Java. 
		lookAndFeelInfo = UIManager.getInstalledLookAndFeels();
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mensagemMenu = new JMenu("Mensagem");
		menuBar.add(mensagemMenu);
		
		JMenuItem novaMenuItem = new JMenuItem("Nova");
		novaMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
		mensagemMenu.add(novaMenuItem);
		
		JMenu formatarMenu = new JMenu("Formatar");
		menuBar.add(formatarMenu);

		JMenu ajudaMenu = new JMenu("Ajuda");
		menuBar.add(ajudaMenu);
		
		JMenuItem sobreMenuItem = new JMenuItem("Sobre");
		ajudaMenu.add(sobreMenuItem);

		JTextArea textArea = new JTextArea();
		getContentPane().add(textArea, BorderLayout.CENTER);
		
		barraStatusPanel = new JPanel();
		FlowLayout flowLayout = (FlowLayout) barraStatusPanel.getLayout();
		flowLayout.setAlignment(FlowLayout.LEFT);
		barraStatusPanel.setBorder(new LineBorder(new Color(0, 0, 0)));
		barraStatusPanel.setVisible(false);
		getContentPane().add(barraStatusPanel, BorderLayout.SOUTH);
		
		JLabel numeroCaracteresLabel = new JLabel("Nº de Caracteres:");
		barraStatusPanel.add(numeroCaracteresLabel);

		// Cria o item de menu como um botão de verificação.
		exibirBarraStatusCheckBoxMenuItem = new JCheckBoxMenuItem("Exibe barra de status");
		
		exibirBarraStatusCheckBoxMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_B, InputEvent.CTRL_DOWN_MASK));
		exibirBarraStatusCheckBoxMenuItem.addActionListener( (actionEvent) ->  exibirBarraStatus() );
		formatarMenu.add(exibirBarraStatusCheckBoxMenuItem);
		
		JMenu aparenciaMenu = new JMenu("Aparência");
		formatarMenu.add(aparenciaMenu);

		// Cria os itens de menu como botões de rádio.
		JRadioButtonMenuItem nimbusRadioButtonMenuItem = new JRadioButtonMenuItem("Nimbus");
		JRadioButtonMenuItem windowsRadioButtonMenuItem = new JRadioButtonMenuItem("Windows");
		JRadioButtonMenuItem windowsClassicRadioButtonMenuItem = new JRadioButtonMenuItem("Windows Classic");
		
		nimbusRadioButtonMenuItem.addActionListener( (actionEvent ) ->  mudarAparencia(nimbusRadioButtonMenuItem.getText()) );
		windowsRadioButtonMenuItem.addActionListener( (actionEvent ) ->  mudarAparencia(windowsRadioButtonMenuItem.getText()) );
		windowsClassicRadioButtonMenuItem.addActionListener( (actionEvent ) ->  mudarAparencia(windowsClassicRadioButtonMenuItem.getText()) );

		aparenciaMenu.add(nimbusRadioButtonMenuItem);
		aparenciaMenu.add(windowsRadioButtonMenuItem);
		aparenciaMenu.add(windowsClassicRadioButtonMenuItem);
		
		ButtonGroup buttonGroup = new ButtonGroup();
		buttonGroup.add(nimbusRadioButtonMenuItem);
		buttonGroup.add(windowsRadioButtonMenuItem);
		buttonGroup.add(windowsClassicRadioButtonMenuItem);

		setTitle("Mensagem de Texto");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 597, 300);
		
		// Define o Nimbus como o look-and-feel default da interface gráfica. 
		mudarAparencia(nimbusRadioButtonMenuItem.getText());
		
		// Ativa o botão de rádio Nimbus como o item de menu default do menu Aparência.
		nimbusRadioButtonMenuItem.setSelected(true);
		
		setVisible(true);
	} // construtor

	/**
	 * Muda a aparência da interface gráfica definindo um novo look-and-feel.
	 */
	public boolean mudarAparencia(String lookAndFeelName) 
	{
		for (LookAndFeelInfo lookAndFeel : lookAndFeelInfo) 
				if (lookAndFeelName.equalsIgnoreCase(lookAndFeel.getName())) 
					try {  
								// Carrega o look-and-feel a ser usado pela GUI. 
								UIManager.setLookAndFeel(lookAndFeel.getClassName());
								
								// Ativa a aparência da GUI alterando o seu look-and-feel.
								SwingUtilities.updateComponentTreeUI(this);
								
					} catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
						showInternalMessageDialog(getContentPane(), "Não foi possível alterar a aparência da interface gráfica.", "Mensagem de Texto", ERROR_MESSAGE);
						return false;
					}
		return true;
	}

	private void exibirBarraStatus() 
	{
		barraStatusPanel.setVisible(exibirBarraStatusCheckBoxMenuItem.isSelected()); 
	}
} // class IgJCheckBoxJRadioButtonMenuItem 