package jvsr.lpv.filmoteca.gui;

import java.awt.Component;
import java.awt.event.KeyEvent;

import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

public class IgArquivo {
	private static JFileChooser fileChooser;
	
	private static JFileChooser getFileChooser() {
		return (fileChooser == null) ? fileChooser = new JFileChooser(): fileChooser;
	}
	
	public static String dialogoAbrirArquivo(Component janela, String titulo) {
		definirPropriedades(titulo, "Abre um aquivo", KeyEvent.VK_A);
		int opcao = fileChooser.showDialog(janela, "Abrir");
		try { return (opcao == JFileChooser.APPROVE_OPTION) ? fileChooser.getSelectedFile().getCanonicalPath():null;
		}catch(Exception e) {
			return null;
		}
	}
	
	private static void definirPropriedades(String titulo, String dicaBotao, int mnemonic ) {
		final String ARQUIVOS_TXT="Arquivos de texto(*txt)",
				EXTENSAO_TXT ="txt",
				ARQUIVOS_RTF="Arquivos de texto(*rft)",
				EXTENSAO_RTF ="rtf";

		if  ( fileChooser == null ) {
			fileChooser = getFileChooser();
			fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
			fileChooser.setFileFilter( new FileNameExtensionFilter(ARQUIVOS_TXT, EXTENSAO_TXT) );
			fileChooser.addChoosableFileFilter(new FileNameExtensionFilter(ARQUIVOS_RTF, EXTENSAO_RTF));
		}
		fileChooser.setApproveButtonToolTipText(dicaBotao);
		fileChooser.setApproveButtonMnemonic(mnemonic);
		fileChooser.setDialogTitle(titulo);
	}
	
}
