package lpv.popup.gui;

import static javax.swing.JOptionPane.ERROR_MESSAGE;
import static javax.swing.JOptionPane.showInternalMessageDialog;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ButtonGroup;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.MenuElement;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.LineBorder;

public class IgJPopupMenu extends JFrame {
	private JRadioButtonMenuItem radioButtonMenuItem[];
	private JPanel barraStatusPanel;
	private JCheckBoxMenuItem exibirBarraStatusCheckBoxMenuItem;
	private UIManager.LookAndFeelInfo lookAndFeelInfo[];
	private int indiceCorPadrao;
	private JTextArea textArea;

	/**
	 * Cria e exibe a GUI.
	 */
	public IgJPopupMenu() {
		final String NIMBUS = "Nimbus", WINDOWS = "Windows", WINDOWS_CLASSIC = "Windows Classic";
		final String cores[] = {"Azul", "Preto", "Verde", "Vermelho"};
		indiceCorPadrao = 1;
		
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

		textArea = new JTextArea();
		getContentPane().add(textArea, BorderLayout.CENTER);
		
		// Cria o menu pop-up para exibir as cores usada para o texto.
		JPopupMenu popupMenu = new JPopupMenu();
		
		// Define a relação entre a área de texto e o menu pop-up. 
		addPopup(textArea, popupMenu);
		
		// Cria os componentes GUI que compõe o menu pop-up.
		radioButtonMenuItem = new JRadioButtonMenuItem[cores.length];
		ButtonGroup coresButtonGroup = new ButtonGroup();

		for (int indice = 0; indice < radioButtonMenuItem.length; indice++) {
			radioButtonMenuItem[indice] = new JRadioButtonMenuItem(cores[indice]);
			popupMenu.add(radioButtonMenuItem[indice]);
			coresButtonGroup.add(radioButtonMenuItem[indice]);
			radioButtonMenuItem[indice].addActionListener( (actionEvent) -> mudarCorTexto(actionEvent) );
		}
		// Ativa o radioButtonMenuItem correspondente a cor padrão. 
		radioButtonMenuItem[indiceCorPadrao].setSelected(true);
		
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
		JRadioButtonMenuItem nimbusRadioButtonMenuItem = new JRadioButtonMenuItem(NIMBUS);
		JRadioButtonMenuItem windowsRadioButtonMenuItem = new JRadioButtonMenuItem(WINDOWS);
		JRadioButtonMenuItem windowsClassicRadioButtonMenuItem = new JRadioButtonMenuItem(WINDOWS_CLASSIC);
		
		nimbusRadioButtonMenuItem.addActionListener( (actionEvent ) ->  mudarAparencia(NIMBUS) );
		windowsRadioButtonMenuItem.addActionListener( (actionEvent ) ->  mudarAparencia(WINDOWS) );
		windowsClassicRadioButtonMenuItem.addActionListener( (actionEvent ) ->  mudarAparencia(WINDOWS_CLASSIC) );

		aparenciaMenu.add(nimbusRadioButtonMenuItem);
		aparenciaMenu.add(windowsRadioButtonMenuItem);
		aparenciaMenu.add(windowsClassicRadioButtonMenuItem);
		
		ButtonGroup lookAndFeelButtonGroup = new ButtonGroup();
		lookAndFeelButtonGroup.add(nimbusRadioButtonMenuItem);
		lookAndFeelButtonGroup.add(windowsRadioButtonMenuItem);
		lookAndFeelButtonGroup.add(windowsClassicRadioButtonMenuItem);

		setTitle("Mensagem de Texto");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 597, 300);
		
		// Define o Nimbus como o look-and-feel default da interface gráfica. 
		mudarAparencia(NIMBUS);
		
		// Ativa o botão de rádio Nimbus como o item de menu default do menu Aparência.
		nimbusRadioButtonMenuItem.setSelected(true);
		
		setVisible(true);
	} // construtor

	/**
	 * Muda a cor do texto.
	 */
	private void mudarCorTexto(ActionEvent actionEvent) {
		Color colors[] = {Color.BLUE, Color.BLACK, Color.GREEN,  Color.RED };
		
		for (int indice = 0; indice < radioButtonMenuItem.length; indice++)
			if (radioButtonMenuItem[indice] == actionEvent.getSource()) 
				textArea.setForeground(colors[indice]);
	}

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

	/**
	 * Exibe a barra de status.
	 */
	private void exibirBarraStatus() 
	{
		barraStatusPanel.setVisible(exibirBarraStatusCheckBoxMenuItem.isSelected()); 
	}

	/**
	 * Relaciona o menu pop-up com o componente GUI executando as seguintes operações:
	 * 
	 * 1. registra o tratador de eventos para esse componente;
	 * 2. exibe o menu pop-up quando o botão do mouse definido no sistema para exibir menu-pop for liberado (operação mouseReleased) sobre esse componente.  
	 */
	private static void addPopup(Component component, final JPopupMenu popup) {
		component.addMouseListener(new MouseAdapter() 
		{ public void mouseReleased(MouseEvent mouseEvent) 
			{ // Verifica o botão se o evento de disparo do menu pop-up ocorreu.
				if (mouseEvent.isPopupTrigger())  
				{ // Atualiza o menu pop-up com o look-and-feel atual.
					popup.updateUI(); 
					
					// Atualiza todos os itens do menu pop-up com o look-and-feel atual. 
					for (MenuElement element : popup.getSubElements()) {
						// Obtém o elemento (o objeto JRadioButtonMenuItem) do menu pop-up.  
						JRadioButtonMenuItem radioButtonMenuItem  = (JRadioButtonMenuItem) element.getComponent();
						
						// Atualiza o elemento do menu pop-up com o look-and-feel atual. 
						radioButtonMenuItem.updateUI();
					}
					// Exibe o menu pop-up.
					popup.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
				} // if
			} // mouseReleased()
		}); // addMouseListener()
	} // addPopup()
} // class IgJPopupMenu 