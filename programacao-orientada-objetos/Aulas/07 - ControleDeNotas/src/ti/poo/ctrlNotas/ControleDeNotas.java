package ti.poo.ctrlNotas;

import ti.poo.ctrlNotas.modelo.Aluno;
import ti.poo.ctrlNotas.modelo.Disciplina;

public class ControleDeNotas {

	public static void main(String[] args) {
		teste();
	}

	private static void teste() {
		float[] notasPOO = {8, 9, 10}, notasLPV = {7.5f, 8.5f}, notaLP = {5, 7, 8, 0, 0};
		Disciplina disciplina = new Disciplina("Lógica de Programação", notaLP);
		Aluno anaPaula = new Aluno("Ana Paula");
		
		System.out.printf("Número máximo de notas de %s = %d\n\n", disciplina.getNome(), disciplina.NUMERO_MAXIMO_NOTAS);
		System.out.println(disciplina);
		
		System.out.printf("Adicionando duas notas na disciplina %s...\n\n", disciplina.getNome());
		disciplina.adicionarNota(9);
		disciplina.adicionarNota(10);
		
		System.out.println(disciplina);
		
		anaPaula.adicionarDisciplina("Programação Orientada a Objetos", notasPOO);
		anaPaula.adicionarDisciplina("Linguagem de Programação Visual", notasLPV);
		
		System.out.println(anaPaula);
		
		System.err.printf("Alterando o nome de %s para Banco de Dados e sua nota de %1.1f para 9.5...\n", anaPaula.obterNomeDisciplina(1), anaPaula.obterNotaDisciplina(1, 0));
		
		anaPaula.alterarNomeDisciplina(1, "Banco de Dados");
		anaPaula.alterarNotaDisciplina(1, 0, 9.5f);
		
		System.out.printf("Novo nome: %s\nNova nota: %1.1f",anaPaula.obterNomeDisciplina(1), anaPaula.obterNotaDisciplina(1, 0));
	}
} // class ControleDeNotas
