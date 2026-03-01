package papr2.modelo;
import static java.util.Calendar.YEAR;;

public class Aluno {
	private String matricula;
	private String curso;
	private String nome;
	private int numAtualDisciplinas;
	private static int quantidadeDeAlunos;

	public static final int NUM_MAX_DISCIPLINAS = 1;

	private Disciplina disciplinas[];

	public Aluno() {
		this.nome = "";
		this.curso = "";
		this.matricula = "TI" + YEAR + ++quantidadeDeAlunos;
		this.disciplinas = new Disciplina[NUM_MAX_DISCIPLINAS];
	}

	public Aluno(String nome, String curso, String matricula) {
		this();
		this.nome = nome;
		this.curso = curso;
		this.matricula = "TI" + YEAR + quantidadeDeAlunos;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	@Override
	public String toString() {
		return String.format("Aluno: %s, curso: %s, matricula: %s", nome, curso, matricula);
	}

	public static int getQuantidadeDeAlunos() {
		return quantidadeDeAlunos;
	}

	public boolean adicionarDisciplina(String nome, float nota) {
		if (numAtualDisciplinas < NUM_MAX_DISCIPLINAS) {
			disciplinas[numAtualDisciplinas++] = new Disciplina(nome, nota);
			return true;
		}
		return false;
	}

}// fim da classe Aluno
