package lpv.curso;

/**
 * @author Prof. Márlon Oliveira da Silva
 */
public class Curso {
	private String nome;
	private int cargaHoraria;
	
	public Curso() {
		nome = "";
	}

	public Curso(String nome, int cargaHoraria) {
		this.nome = nome;
		this.cargaHoraria = cargaHoraria;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getCargaHoraria() {
		return cargaHoraria;
	}

	public void setCargaHoraria(int cargaHoraria) {
		this.cargaHoraria = cargaHoraria;
	}

	@Override
	public String toString() {
		return String.format("Curso: %s, Carga horária: %d h", nome, cargaHoraria);
	}
} // class Curso
