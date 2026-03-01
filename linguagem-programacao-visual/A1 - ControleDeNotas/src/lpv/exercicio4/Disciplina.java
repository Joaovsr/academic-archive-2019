package lpv.exercicio4;

public class Disciplina {
	private String nome, avaliacoes[];
	private float notas[];
	
	public Disciplina(String nome, float[] notas, String avaliacoes[]) {
		this.nome = nome;
		this.notas = notas;
		this.avaliacoes = avaliacoes;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public Float obterNota(int posicao) {
		System.out.println(notas[posicao]);
		return notas[ (posicao >= 0 && posicao < notas.length) ? posicao : null];
	}
	
	public String obterNomeAvaliacao(int posicao) {
		return avaliacoes[ posicao >=0 && posicao < avaliacoes.length ? posicao : null ];
	}

	public String obterAvaliacoes() {
		StringBuilder avaliacoesStringBuilder = new StringBuilder();
		for(int i = 0; i<notas.length; i++)
			avaliacoesStringBuilder.append(String.format( "%s = %2.0f\n", avaliacoes[i], notas[i]) );

		return avaliacoesStringBuilder.toString();
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Disciplina)
			return nome.equalsIgnoreCase( ((Disciplina) obj).nome );
		else 
			return false;
	}
	
	public String toString() {
		return String.format("Disciplina: %s\n%s",nome , obterAvaliacoes());
	}
} // Class Disciplina
