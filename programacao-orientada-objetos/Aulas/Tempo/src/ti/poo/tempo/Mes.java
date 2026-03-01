package ti.poo.tempo;

public class Mes {
	private int numeroDias, numeroMes;
	private String nome;
	
	public Mes() {
	}
	
	public Mes(int numeroDias, int numeroMes, String nome) {
		super();
		this.numeroDias = numeroDias;
		this.numeroMes = numeroMes;
		this.nome = nome;
	}

	public int getNumeroMes() {
		return numeroMes;
	}

	public void setNumeroMes(int numeroMes) {
		this.numeroMes = numeroMes;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getNumeroDias() {
		return numeroDias;
	}

	public void setNumeroDias(int numeroDias) {
	    if (validarNumeroDias(numeroDias))
	       this.numeroDias = numeroDias;
	}

	/**
	 * Valida o número de dias de um determinado mês do ano, identificados, respectivamente, pelos parâmetros numeroMes e ano.
	 */
	public static boolean validarNumeroDias(int numeroDias, int numeroMes, int ano) {
	      // Mayara, coloque aqui o código de validação que você colocou dentro do método setNdias.
		return true;
	}
	
	/**
	 * Valida o número de dias do mês identificado pela variável de instância numeroMes e pelo ano obtido da data do sistema operacional.
	 */
	private boolean validarNumeroDias(int numeroDias) {
		return validarNumeroDias(numeroDias, numeroMes, Tempo.ano());
	}
} // class Mes
