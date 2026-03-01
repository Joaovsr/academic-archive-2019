package lpv.progressbar.gui;

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;

public class IgJProgressBar extends JFrame {

	/**
	 * Cria e exibe a GUI.
	 */
	public IgJProgressBar() {
		JPanel buttonPanel = new JPanel();
		getContentPane().add(buttonPanel, BorderLayout.SOUTH);
		
		JButton okButton = new JButton("OK");
		okButton.addActionListener( (e) -> System.exit(0) );
		buttonPanel.add(okButton);
		
		JPanel progressBarPanel = new JPanel();
		getContentPane().add(progressBarPanel, BorderLayout.CENTER);
		progressBarPanel.setLayout(null);
		
		JLabel label = new JLabel("Copiando arquivos...");
		label.setBounds(10, 11, 185, 14);
		progressBarPanel.add(label);
		
		// Cria a barra de progresso.
		final JProgressBar progressBar = new JProgressBar();
		
		// Exibe o valor percentual da barra de progresso.
		progressBar.setStringPainted(true);
		
		// Define a posição e o tamanho da barra de progresso.
		progressBar.setBounds(10, 36, 342, 25);
		
		// Adiciona a barra de progresso no painel.
		progressBarPanel.add(progressBar);
		
		addWindowListener(new WindowAdapter() {
			public void windowOpened(WindowEvent e) {
				// Cria uma thread para atualizar a barra de progresso.
				Thread thread = new Thread(new Runnable() {
					@Override
					public void run() {
						atualizarBarraProgresso(progressBar);
					}
				});
				// Inicia a thread, ou seja, solicita ao Java que execute o método run dessa thread para atualizar a barra de progresso. 
				thread.start();
			}
		});
		
		setTitle("JProgressBar Test");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 380, 148);
		setVisible(true);
	} // construtor
	
	/**
	 * Atualiza a barra de progresso.
	 */
	private void atualizarBarraProgresso(JProgressBar progressBar) {
		for (int valor = 10; valor <= 100; valor+=10) {
			final int v = valor;
			
			// Antes de atualizar a barra de progresso faz uma pausa no processamento. Somente a thread responsável pela atualização é pausada.
			pausa(200);
			
			/* Atualiza a barra de progresso sem interferir no tratamento de eventos do Java, ou seja, sem interferir na EDT (Event Dispatch Thread), thread responsável por tratar os eventos de componentes Swing. 
			     A atualização de componentes Swing sempre deve ser efeita usando a EDT, como é feito na linha abaixo. 
			     Programas que ignoram essa regra podem funcionar corretamente na maioria das vezes, mas estão sujeitos a erros imprevisíveis que são difíceis de reproduzir. 
			 */
			SwingUtilities.invokeLater( () -> progressBar.setValue(v) );
		}
	}
	
	/**
	 * Faz uma pausa de milissegundos.
	 */
	private boolean pausa(long tempo) {
		try {   Thread.sleep(tempo);
		           return true;
		} catch (InterruptedException exception) {
			return false;
		}
	}
} // class IgJProgressBar 