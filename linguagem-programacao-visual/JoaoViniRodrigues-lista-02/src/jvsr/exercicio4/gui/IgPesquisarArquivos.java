package jvsr.exercicio4.gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JTextPane;

public class IgPesquisarArquivos extends JDialog {
	private JTextField inputTextField;
	private JTextPane outputTextPane;
	private String canonicalPath = File.listRoots()[0].toString();
	private JButton selecionarButton;
	/**
	 * Create the dialog.
	 */
	public IgPesquisarArquivos() {
		setTitle("Pesquisar Arquivos");
		setBounds(100, 100, 415, 363);
		
		JPanel panel = new JPanel();
		getContentPane().add(panel, BorderLayout.NORTH);
		
		JLabel diretorioLabel = new JLabel("Diretório");
		diretorioLabel.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(diretorioLabel);
		
		inputTextField = new JTextField();
		panel.add(inputTextField);
		inputTextField.setColumns(15);
		
		selecionarButton = new JButton("Selecionar...");
		panel.add(selecionarButton);
		
		outputTextPane = new JTextPane();
		getContentPane().add(outputTextPane, BorderLayout.CENTER);
		
		inputTextField.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				
				if (e.getExtendedKeyCode() == 10) 
					pesquisarDiretorio();
				
				else 
					atualizarLista();
			}

		});
		
		
		selecionarButton.addActionListener((e) -> selecionarDiretorio());
		
		atualizarLista();
		
		setVisible(true);
	}

	private void pesquisarDiretorio( ) {
		String canonicalPathAux = File.listRoots()[0].toString() +inputTextField.getText();
		System.out.println(canonicalPathAux);
		try {
			File arquivo = new File(canonicalPathAux);
			arquivo.list();
		}catch (Exception e) {
			return;
		}
		canonicalPath = canonicalPathAux;
		atualizarLista();
	}
	private void atualizarLista() {
		File arquivo = new File(canonicalPath);
		
		StringBuilder lista = new StringBuilder();
		String inputDir = inputTextField.getText();

		for (int i = 0; i < arquivo.listFiles().length; i++) {
			String dir = arquivo.listFiles()[i].toString();
			if(dir.contains(inputDir)) 
				lista.append(dir + "\n");
		}

		outputTextPane.setText(lista.toString());
	}
	
	private void selecionarDiretorio() {
		canonicalPath = IgSelecionarDiretorio.dialogoSelecionarDiretorio(this);
		atualizarLista();
	}
}
