package papr2.modelo;

public class Disciplina {
  private String nome;
  private float nota;

  public Disciplina() {
	nome = "";
  }

  public Disciplina(String nome, float nota) {
	this();
	
	this.nome = nome;
	this.nota = nota;
  }

  public String getNome() {
	return nome;
  }

  public void setNome(String nome) {
	this.nome = nome;
  }

  public float getNota() {
	return nota;
  }

  public void setNota(float nota) {
	this.nota = nota;
  }

  @Override
  public String toString() {
	return "Disciplina [nome=" + nome + ", nota=" + nota + "]";
  }
  
}// fim da classe Disciplina
