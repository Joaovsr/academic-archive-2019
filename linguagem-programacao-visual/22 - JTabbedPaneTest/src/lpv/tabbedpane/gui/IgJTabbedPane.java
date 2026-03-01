package lpv.tabbedpane.gui;

import static javax.swing.JOptionPane.ERROR_MESSAGE;
import static javax.swing.JOptionPane.showInternalMessageDialog;

import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.JTextArea;
import java.awt.BorderLayout;

public class IgJTabbedPane extends JFrame {
	private UIManager.LookAndFeelInfo lookAndFeelInfo[];

	/**
	 * Cria e exibe a GUI.
	 */
	public IgJTabbedPane() {
			final String NIMBUS = "Nimbus", WINDOWS = "Windows", WINDOWS_CLASSIC = "Windows Classic";
			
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

			// Exibe a caixa de diálogo Sobre.
			sobreMenuItem.addActionListener( (e) -> new IgSobre(IgJTabbedPane.this) );
			
			JMenu aparenciaMenu = new JMenu("Aparência");
			formatarMenu.add(aparenciaMenu);

			// Cria os itens de menu como botões de rádio.
			JRadioButtonMenuItem nimbusRadioButtonMenuItem = new JRadioButtonMenuItem(NIMBUS);
			JRadioButtonMenuItem windowsRadioButtonMenuItem = new JRadioButtonMenuItem(WINDOWS);
			JRadioButtonMenuItem windowsClassicRadioButtonMenuItem = new JRadioButtonMenuItem(WINDOWS_CLASSIC);
			
			nimbusRadioButtonMenuItem.addActionListener( (actionEvent ) ->  mudarAparencia(NIMBUS) );
			windowsRadioButtonMenuItem.addActionListener( (actionEvent ) ->  mudarAparencia(WINDOWS) );
			windowsClassicRadioButtonMenuItem.addActionListener( (actionEvent ) ->  mudarAparencia(WINDOWS_CLASSIC) );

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
			setBounds(100, 100, 790, 458);
			
			// Define o Nimbus como o look-and-feel default da interface gráfica. 
			mudarAparencia(NIMBUS);
			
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
} // class IgJTabbedPane