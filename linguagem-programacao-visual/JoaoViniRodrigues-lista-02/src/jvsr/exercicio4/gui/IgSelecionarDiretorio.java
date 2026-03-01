package jvsr.exercicio4.gui;

import java.awt.Component;

import javax.swing.JFileChooser;

public class IgSelecionarDiretorio {
	private static JFileChooser fileChooser;
	
	private static JFileChooser getFileChooser() {
		return (fileChooser == null) ? fileChooser = new JFileChooser(): fileChooser;
	}
	
	public static String dialogoSelecionarDiretorio(Component janela) {
		definirPropriedades("Selecionar Diretório", "selecionar diretório");
		int opcao = fileChooser.showDialog(janela, "Selecionar");
		try { return (opcao == JFileChooser.APPROVE_OPTION) ? fileChooser.getSelectedFile().getCanonicalPath():null;
		}catch(Exception e) {
			return null;
		}
	}
	
	private static void definirPropriedades(String titulo, String dicaBotao ) {

		if  ( fileChooser == null ) {
			fileChooser = getFileChooser();
			fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
			//fileChooser.setCurrentDirectory(new File(DIRETORIO_ATUAL));
		}
		fileChooser.setApproveButtonToolTipText(dicaBotao);
		fileChooser.setDialogTitle(titulo);

	}
}
