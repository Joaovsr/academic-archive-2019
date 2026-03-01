package lvp.editor.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.LineBorder;

import static lvp.editor.arquivo.Arquivo.*;
import static javax.swing.JOptionPane.*;

public class IgEditorTexto extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextArea textArea;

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
		container.add(textArea, BorderLayout.CENTER);
		
		JButton novoButton = new JButton("Novo");
		novoButton.setMnemonic(KeyEvent.VK_N);
		botoesPane.add(novoButton);
		
		JButton abrirButton = new JButton("Abrir ...");
		abrirButton.setMnemonic(KeyEvent.VK_A);
		botoesPane.add(abrirButton);
		
		JButton gravarButton = new JButton("Gravar...");
		gravarButton.setMnemonic(KeyEvent.VK_G);
		botoesPane.add(gravarButton);

		gravarButton.addActionListener((e)-> gravarArquivo());
		novoButton.addActionListener((e) -> novaMensagem());
		abrirButton.addActionListener((e) -> abrirArquivo() );
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Editor de Texto");
		setBounds(100, 100, 800, 600);
		setVisible(true);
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
