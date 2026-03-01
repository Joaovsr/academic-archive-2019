package lpv.curso;

import java.util.ArrayList;
import java.util.List;

import lpv.curso.gui.IgCadastrarCurso;

import static javax.swing.JOptionPane.*;

/**
 * @author Prof. Márlon Oliveira da Silva
 */
public class CadastrarCurso {
	// Cria a lista para receber os cursos que serão cadastrados.
	private static List<Curso> cursoList = new ArrayList<>();

	/**
	 *  Cria e exibe a GUI Cadastrar Curso.
	 */
	public static void main(String[] args) {
		new IgCadastrarCurso();
	}
	
	/**
	 * Cadastra o curso na lista.
	 */
	public static void cadastrarCurso(Curso curso) {
		cursoList.add(curso);
	}

	/**
	 * Exibe os cursos cadastrados em uma caixa de diálogo.
	 */
	public static void relatorio() {
		StringBuilder relatorioBuilder = new StringBuilder();
				
		// Otém os cursos cadastrados na lista.
		for (Curso curso : cursoList) {
			relatorioBuilder.append(curso.toString());
			relatorioBuilder.append("\n");
		}
		
		showMessageDialog(null, relatorioBuilder, "Cursos Cadastrados", INFORMATION_MESSAGE);
	}
} // class CadastrarCurso