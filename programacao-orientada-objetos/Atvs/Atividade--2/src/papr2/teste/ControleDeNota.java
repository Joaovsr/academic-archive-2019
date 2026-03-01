package papr2.teste;

import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.CLOSED_OPTION;

import static papr2.componentes.EntradaESaida.*;

import papr2.componentes.EntradaESaida;
import papr2.modelo.Aluno;

public class ControleDeNota {

  private final String NOME_PROGRAMA = "Controle de Nota",
		CADASTRAR = "Cadastrar", 
		PESQUISAR = "Pesquisar",
		PESQUISAR_DISCIPLINA = "Pesquisar Disciplina",
		ALTERAR = "Alterar", 
		EXCLUIR = "Excluir", 
		RELATORIO = "Relatorio",
		ESCOLHA = "Escolha uma opção abaixo.";
  
  private final int NUMERO_DE_ALUNOS_DA_TURMA;
  private int alunosMatriculado;
  
  public static void main(String[] args) {
	new ControleDeNota();
  }
  
  public ControleDeNota() {
	NUMERO_DE_ALUNOS_DA_TURMA = 20;
	Aluno[] turma = criarTurma();
	menu(turma);
  }
  
  private Aluno[] criarTurma() {
	return new Aluno[ NUMERO_DE_ALUNOS_DA_TURMA ];
  }

  public void menu(Aluno[] turma) {
	int opcao;
	String[] opcoes = {CADASTRAR, PESQUISAR, ALTERAR, EXCLUIR, RELATORIO};
	do {
	  opcao = EntradaESaida.menu(NOME_PROGRAMA, ESCOLHA, opcoes);
      switch (opcao) {
        case 0: cadastrarAluno(turma);break;
        case 1: pesquisarAluno(turma);break;
        case 2: alterarAluno(turma);break;
        case 3: excluirAluno(turma);break;
        case 4: relatorio(turma);break;
      }
	}while (opcao != CLOSED_OPTION);
	
	System.exit(0);
  }
  
  //metodos
  public void cadastrarAluno(Aluno[] turma) {
	String[] prompt = {"Nome do Aluno:", "Curso:", "Matricula"};
	Aluno aluno = new Aluno();
	if (lerDadosAluno(aluno,prompt, CADASTRAR, false)) {
	  int i = 0;
	  boolean condicao;
	  turma[alunosMatriculado] = aluno;
	  //cadastrando disciplinas
	  do {
		String nome = lerString(CADASTRAR, ++i + "ª Disciplina");
		float nota = Float.parseFloat(lerString(CADASTRAR, "Nota"));
		condicao = turma[alunosMatriculado].adicionarDisciplina(nome, nota);
	  } while(condicao);
	}
	System.out.println(turma[alunosMatriculado]);
	alunosMatriculado++;
  }
  
  public void pesquisarAluno(Aluno[] turma) {
	String nome = lerString(PESQUISAR, "Forneça o nome do aluno.");
	Aluno aluno = pesquisarAluno(turma, nome);
	if(aluno == null)
	  msgErro(PESQUISAR, "O aluno " + nome + " não está cadastrado no estoque.");
	else
	  msgTexto(PESQUISAR, aluno.toString());
  }
  //PESQUISAR DISCIPLINA
  public void pesquisarDisciplina(Aluno[] alunos) {}
  //-----------------------------
  
  public void alterarAluno(Aluno[] turma) {
	String[] prompt = {"Nome do Aluno:", "Curso:", "Matricula"};
	String nome = lerString(ALTERAR, "Forneça o nome do aluno.");
	Aluno aluno = pesquisarAluno(turma, nome);
	lerDadosAluno(aluno, prompt, ALTERAR, false);
  }
  
  public void excluirAluno(Aluno[] turma) {
	String nome = lerString(EXCLUIR, "Forneça o nome do aluno.");
	Aluno aluno = pesquisarAluno(turma, nome);
	int indice = obterLocalizacaoAluno(turma, nome);
	if (aluno != null) {
	  turma[indice] = null;
	  msgInfo(EXCLUIR, "Aluno excluído.");
	}else {
	  msgErro(EXCLUIR, "Aluno não cadastrado.");
	}
  }
  
  public void relatorio(Aluno[] turma) {
	for (int i = 0; i < turma.length; i++) {
      System.out.println(turma[i]);
	}
	
  }
  
  //metodos privados
  private boolean lerDadosAluno(Aluno aluno, String[] prompt, String titulo, boolean opcional) {
	String nome = lerString(titulo,prompt[0]);
	if (nome == null) return false;
	else if (!nome.equals("")) aluno.setNome(nome);
	
	String curso = lerString(titulo,prompt[1]);
	if (curso == null) return false;
	else if (!curso.equals("")) aluno.setCurso(curso);
	
	String mat = lerString(titulo,prompt[2]);
	if (mat == null) return false;
	else if (!mat.equals("")) aluno.setMatricula(nome);
	
	
	return true;
  }
  private Aluno pesquisarAluno(Aluno[] turma, String nome) {
	 int indice = obterLocalizacaoAluno(turma,nome);
	 //  Verifica se o nome do produto foi localizado no estoque.
	 return (indice != -1) ? turma[indice] : null; 
  }
  private int obterLocalizacaoAluno(Aluno[] turma, String nome) {
    for (int indice = 0; indice < turma.length; indice++) 
	  if (nome.equalsIgnoreCase(turma[indice].getNome()))
		return indice;  
	return -1; 	
  }
  private Aluno pesquisarMatricula(Aluno[] alunos, String matricula) {}
  private Float pesquisarDisciplina(Aluno aluno, String nome) {}
}