package lpv.sms.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.LineBorder;

import static javax.swing.JOptionPane.*;

/**
 * @author Prof. Márlon Oliveira da Silva
 */
public class IgMensagemTexto extends JDialog {
	private JTextArea mensagemTextArea;
	
	/**
	 * Cria e exibe a GUI.
	 */
	public IgMensagemTexto() {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});

		setTitle("Mensagem de Texto");
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		
		// Cria um painel para organizar os botões da GUI.
		JPanel botoesPanel = new JPanel();
		
		// Define o alinhamento centralizado para o painel. 
		botoesPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

		// Obtém o painel de conteúdo (contêiner) da janela.
		Container container = getContentPane();

		// Adiciona o painel na região sul da janela.
		container.add(botoesPanel, BorderLayout.SOUTH);

		// Cria a área de texto.
		mensagemTextArea = new JTextArea();
		
		// Define que a quebra automática das linhas da área de texto ocorra entre as palavras que compõem as linhas de texto.
		mensagemTextArea.setWrapStyleWord(true);
		
		// Define a quebra automática das linhas da área de texto.
		mensagemTextArea.setLineWrap(true);
		
		// Define a borda da área de texto.
		mensagemTextArea.setBorder(new LineBorder(Color.LIGHT_GRAY));
		
		// Adiciona a área de texto na região central da janela.
		container.add(mensagemTextArea, BorderLayout.CENTER);

		JButton novaButton = new JButton("Nova");
		novaButton.setMnemonic(KeyEvent.VK_N);
		botoesPanel.add(novaButton);

		JButton enviarButton = new JButton("Enviar");
		enviarButton.setMnemonic(KeyEvent.VK_E);
		botoesPanel.add(enviarButton);
		
		JButton sairButton = new JButton("Sair");
		sairButton.setMnemonic(KeyEvent.VK_S);
		botoesPanel.add(sairButton);

		// Envia a mensagem de texto.
		enviarButton.addActionListener( (e)  -> enviarMensagem() );
		
		// Limpa a área de texto.
		novaButton.addActionListener( (e)  -> { mensagemTextArea.setText(""); mensagemTextArea.requestFocus(); } );
		
		// Finaliza o programa.
		sairButton.addActionListener( (e)  -> System.exit(0) );

		setVisible(true);
	} // construtor

	/**
	 * Simula o envio da mensagem de texto. 
	 */
	private void enviarMensagem() {
		showMessageDialog(this, "Mensagem enviada.", "Mensagem de Texto", INFORMATION_MESSAGE);
		mensagemTextArea.requestFocus();
	} 
}  // class IgMensagemTexto