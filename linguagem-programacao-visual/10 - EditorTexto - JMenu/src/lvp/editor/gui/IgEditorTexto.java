package lvp.editor.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.LineBorder;

import static lvp.editor.arquivo.Arquivo.*;
import static javax.swing.JOptionPane.*;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;
import java.awt.event.InputEvent;

public class IgEditorTexto extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextArea textArea;
	private int tamanhoFonte= 12;

	/**
	 * Create the dialog.
	 */
	public IgEditorTexto() {
		
		Container container = getContentPane();
		container.setLayout(new BorderLayout());
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) { finalizar(); }
		});

		JPanel botoesPane = new JPanel();
		FlowLayout fl_buttonPane = new FlowLayout(FlowLayout.CENTER);
		botoesPane.setLayout(fl_buttonPane);
		container.add(botoesPane, BorderLayout.SOUTH);

		textArea = new JTextArea();
		textArea.setWrapStyleWord(true);
		textArea.setLineWrap(true);
		textArea.setBorder(new LineBorder(Color.LIGHT_GRAY));
		textArea.setFont(new Font(Font.SANS_SERIF,Font.PLAIN, tamanhoFonte));
		
		container.add(new JScrollPane(textArea), BorderLayout.CENTER);
		
		JButton novoButton = new JButton("Novo");
		novoButton.setMnemonic(KeyEvent.VK_N);
		botoesPane.add(novoButton);
		novoButton.addActionListener((e) -> novaMensagem());
		
		JButton abrirButton = new JButton("Abrir ...");
		abrirButton.setMnemonic(KeyEvent.VK_A);
		botoesPane.add(abrirButton);
		abrirButton.addActionListener((e) -> abrirArquivo() );
		
		JButton gravarButton = new JButton("Gravar...");
		gravarButton.setMnemonic(KeyEvent.VK_G);
		botoesPane.add(gravarButton);
		gravarButton.addActionListener((e)-> gravarArquivo());
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu arquivoMenu = new JMenu("Arquivo");
		menuBar.add(arquivoMenu);
		
		JMenuItem novoMenuItem = new JMenuItem("Novo");
		arquivoMenu.add(novoMenuItem);
		novoMenuItem.addActionListener((e) -> novaMensagem());
		
		JMenuItem abrirMenuItem = new JMenuItem("Abrir...");
		arquivoMenu.add(abrirMenuItem);
		abrirMenuItem.addActionListener((e) -> abrirArquivo() );
		
		JMenuItem gravarMenuItem = new JMenuItem("Gravar...");
		arquivoMenu.add(gravarMenuItem);
		gravarMenuItem.addActionListener((e)-> gravarArquivo());
		
		JMenuItem sairMenuItem = new JMenuItem("Sair");
		arquivoMenu.add(sairMenuItem);
		sairMenuItem.addActionListener((e) -> finalizar());
		
		JMenu FormatarMenu = new JMenu("Formatar");
		menuBar.add(FormatarMenu);
		
		JMenuItem fonteMenuItem = new JMenuItem("Fonte...");
		FormatarMenu.add(fonteMenuItem);
		
		JMenu zoomMenu = new JMenu("Zoom");
		FormatarMenu.add(zoomMenu);
		
		JMenuItem aumentarTamanhoMenuItem = new JMenuItem("Aumentar o tamanho do texto");
		aumentarTamanhoMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_EQUALS, InputEvent.CTRL_DOWN_MASK));
		zoomMenu.add(aumentarTamanhoMenuItem);
		aumentarTamanhoMenuItem.addActionListener((e)-> aumentarFonte());
		
		JMenuItem diminuirTextoMenuItem = new JMenuItem("Diminuir o tamanho do texto");
		diminuirTextoMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_MINUS, InputEvent.CTRL_DOWN_MASK));
		zoomMenu.add(diminuirTextoMenuItem);
		diminuirTextoMenuItem.addActionListener((e) -> diminuirFonte());
		
		JMenu ajudaMenu = new JMenu("Ajuda");
		menuBar.add(ajudaMenu);
		
		JMenuItem ajudaMenuItem = new JMenuItem("Exibir Ajuda");
		ajudaMenu.add(ajudaMenuItem);
		
		JMenuItem sobreMenuItem = new JMenuItem("Sobre o Editor de Texto");
		ajudaMenu.add(sobreMenuItem);
		sobreMenuItem.addActionListener((e)-> sobre());

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Editor de Texto");
		setBounds(100, 100, 800, 600);
		setVisible(true);
	}

	private void sobre() {
		try {
			Runtime.getRuntime().exec("c:\\windows\\system32\\winver.exe");
		} catch (IOException e) {
			showMessageDialog(this, "Não foi possível executar o programa winver.exe", "Editor de Texto", ERROR_MESSAGE);
			e.printStackTrace();
		}
	}

	private void diminuirFonte() {
		textArea.setFont(new Font(Font.SANS_SERIF,Font.PLAIN, --tamanhoFonte));
	}

	private void aumentarFonte() {
		textArea.setFont(new Font(Font.SANS_SERIF,Font.PLAIN, ++tamanhoFonte));
	}

	private void gravarArquivo() {
		String nomeArquivo = IgArquivo.dialogoGravarArquivo(this, "Gravar Arquivo");
		if (nomeArquivo != null) {
			
			String extensao = obterExtensao(nomeArquivo);
			nomeArquivo = String.format("%s%s", nomeArquivo,extensao != null ? "": ".txt");
			
			String texto = textArea.getText();
			
			try { 
				gravar(nomeArquivo, texto);
			}catch(IOException e) {
				showMessageDialog(this, String.format("Erro ao gravar o arquivo.\n\n%s", nomeArquivo), "Gravar Arquivo", ERROR_MESSAGE);
			}
		}
	
	}

	private void abrirArquivo() {
		String nomeArquivo = IgArquivo.dialogoGravarArquivo(this, "Abrir Arquivo");
		if (nomeArquivo !=null) {
			String extensao = obterExtensao(nomeArquivo);
			nomeArquivo = String.format("%s%s", nomeArquivo,extensao != null ? "": ".txt");
						
			try { 
				String texto = abrir(nomeArquivo);
				textArea.setText(texto);
			}catch(IOException e) {
				showMessageDialog(this, String.format("Erro ao abrir o arquivo.\n\n%s", nomeArquivo), "Abrir Arquivo", ERROR_MESSAGE);
			}
		}
	}
	
	private void novaMensagem( ) {
		textArea.setText("");
		textArea.requestFocus();
	}

	private void finalizar() {
		System.exit(0);
	}
}
