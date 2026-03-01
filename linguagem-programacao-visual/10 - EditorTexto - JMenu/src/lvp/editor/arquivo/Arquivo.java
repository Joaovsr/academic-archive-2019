package lvp.editor.arquivo;

import java.io.FileNotFoundException;
import java.io.IOException;

public class Arquivo {
	public static void gravar(String nomeArquivo, String texto ) throws FileNotFoundException, IOException {
		try (TextFile textFile = new TextFile() )  {
			textFile.create(nomeArquivo);
			textFile.write(texto);
		}
	}
	
	public static String abrir(String nomeArquivo) throws FileNotFoundException, IOException {
		try (TextFile textFile = new TextFile(nomeArquivo) )  {
			return textFile.read();
		}
	}
	
	public static String obterExtensao(String nomeArquivo) {
		try {return nomeArquivo.substring(nomeArquivo.lastIndexOf('.')+1);
		}catch(Exception e) {
			return null;
		}
	}
	public static String obterNomeSemExtensao(String nomeArquivo) {
		int posicaoPonto = verificarExtensao(nomeArquivo);
		return (posicaoPonto != -1) ? nomeArquivo.substring(0, posicaoPonto):nomeArquivo;
	}

	public static int verificarExtensao(String nomeArquivo) {
		return nomeArquivo != null ? nomeArquivo.lastIndexOf(".") : -1;
	}
}
