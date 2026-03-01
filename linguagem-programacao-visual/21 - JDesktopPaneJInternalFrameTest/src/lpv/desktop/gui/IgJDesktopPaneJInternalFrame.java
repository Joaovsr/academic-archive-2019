package lpv.desktop.gui;

import static javax.swing.JOptionPane.ERROR_MESSAGE;
import static javax.swing.JOptionPane.showInternalMessageDialog;

import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;
import javax.swing.UnsupportedLookAndFeelException;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class IgJDesktopPaneJInternalFrame extends JFrame {
	private UIManager.LookAndFeelInfo lookAndFeelInfo[];
	private List<JInternalFrame> internalFrameList;
	private JDesktopPane desktopPane;
	private int x = 0, y = 0;

	/**
	 * Cria e exibe a GUI.
	 */
	public IgJDesktopPaneJInternalFrame() {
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
			
			// Cria uma janela interna para edição de uma nova mensagem sempre que esse botão for acionado.
			novaMenuItem.addActionListener( (e) ->  novaMensagem() );
			
			JMenu formatarMenu = new JMenu("Formatar");
			menuBar.add(formatarMenu);

			JMenu ajudaMenu = new JMenu("Ajuda");
			menuBar.add(ajudaMenu);
			
			JMenuItem sobreMenuItem = new JMenuItem("Sobre");
			ajudaMenu.add(sobreMenuItem);
			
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

			// Define o Nimbus como o look-and-feel default da interface gráfica. 
			mudarAparencia(NIMBUS);
			
			// Ativa o botão de rádio Nimbus como o item de menu default do menu Aparência.
			nimbusRadioButtonMenuItem.setSelected(true);
			
			// Cria um contêiner ou um painel da área de trabalho para gerenciar uma interface de vários documentos,  MDI -  Multiple-Document Interface.
			desktopPane = new JDesktopPane();
			
			// Adiciona o painel da área de trabalho ao contêiner da janela.  
			getContentPane().add(desktopPane);
			
			// Cria uma lista para organizar as janelas internas que serão exibidas na área de trabalho. 
			internalFrameList = new ArrayList<>();

			addWindowListener(new WindowAdapter() {
				@Override
				public void windowClosing(WindowEvent e) {
					finalizar();
					System.exit(0);
				}
			});
			
			setTitle("Mensagem de Texto");
			setBounds(100, 100, 1150, 770);
			setVisible(true);
	} // construtor

	/**
	 *  Cria uma janela interna para edição de uma nova mensagem.
	 *  Retorna uma lista atualizada com a relação de todas as janelas internas que estão abertas na área de trabalho.   
	 */
	private List<JInternalFrame> novaMensagem() {
		// Cria a janela interna.
		JInternalFrame internalFrame = criarJanelaInterna();
		
		// Adiciona a janela interna na lista de janelas que foram criadas para edição de mensagem. 
		internalFrameList.add(internalFrame);
		
		// Exibe a janela interna.
		internalFrame.setVisible(true);
		
		return internalFrameList; 
	}

	/**
	 * Cria e retorna uma janela interna com uma área de texto para edição da mensagem.
	 */
	private JInternalFrame criarJanelaInterna() {
		// Cria a janela interna.
		JInternalFrame internalFrame = new IgJInternalFrame(String.format("Mensagem %02d", internalFrameList.size() + 1));
		
		// Registra o tratador de eventos da janela interna. 
		internalFrame.addInternalFrameListener(new InternalFrameAdapter() {
			/**
			 * Quando a janela interna é fechada, ela é removida da lista que organiza as janelas que estão abertas na área de trabalho.
			 */
			@Override
			public void internalFrameClosing(InternalFrameEvent e) {
				finalizar(internalFrame);
			}
		});
		
		// Cada janela interna criada pelo usuário deve ser adicionada ao painel da área de trabalho para criar a interface de vários documentos. 
		desktopPane.add(internalFrame);
		
		// Define e incremena as coordenadas da janela interna para que elas sejam exibidas em efeito cascata. 
		internalFrame.setLocation(30 + x, 30 + y);
		x+= 30;
		y+= 30;
		
		return internalFrame;
	}

	/**
	 * Remove a janela interna da lista e fecha a janela.
	 */
	private void finalizar(JInternalFrame internalFrame) {
		// Remove a janela interna da lista.
		SwingUtilities.invokeLater( () ->  internalFrameList.remove(internalFrame) );
		
		// Libera a memória consumida pela janela.
		internalFrame.dispose() ;
	}
	
	/**
	 * Fecha e remove da lista todas as janelas internas que estão abertas na área de trabalho.
	 */
	private void finalizar() {
		// Fecha todas as janelas internas que estão abertas na área de trabalho.
		for (JInternalFrame internalFrame : internalFrameList) 
			internalFrame.dispose();
		
		// Remove todas as janelas internas da lista. 
		internalFrameList.clear();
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
} // class IgJDesktopPaneJInternalFrame  