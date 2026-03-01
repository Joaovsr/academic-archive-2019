package ti.poo.calculardias;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Mes {
	/* 
	 * NOTAS IMPORTANTES: 
	 * 
	 * 		1. Fiz questão de usar o tipo de dado primitivo byte para representar o número e o número de dias do mês para economizar memória (8 bits = 1 byte) e 
	 *              também porque o domínio de valores de –128 a +127 ser suficiente para representá-lo.
	 *             
	 *          2. Fiz questão de usar o tipo de dado primitivo short para representar o ano para economizar memória (16 bits = 2 bytes) e 
	 *               também porque o domínio de valores de –32.768 a +32.767 ser suficiente para representá-lo.
	 *              
	 * 		  3. Apesar do tópico array (vetor) ter sido apresentado depois desse exercício, usei vetor para simplificar a solução e 
	 *                por ter a mesma sintaxe e conceito que vocês já possuem de Lógica de Programação.
	 *                
	 *           4. Como exercício de lógica de programação é uma boa prática escrever um método para calcular o número de dias entre duas datas, 
	 *                mas como programador profissional você não deve fazer isso e sim procurar na API ou biblioteca de classes da linguagem, os recursos
	 *                que permitem fazer esse cálculo, por isso incluí uma segunda versão privada do método calcularDias que faz isso usando os recursos 
	 *                de manipulação de data introduzidos no Java 8.   
	 *           
	 */
	private String nome;
	private byte numero, numeroDias;
	
	// Meses do ano.
	private static String[] meses = {"janeiro", "fevereiro", "março", "abril" , "maio", "junho", "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"};
	
	// Número de dias dos meses do ano.
	private static byte[] dias = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
	
	// Registra o número de objetos do tipo Mes que são criados.
	public static int quantidadeMes;

	public static final short ANO_INCIAL = 1900;

	/**
	 *  Inicia o objeto com os valores obtidos do sistema operacional.
	 */
	public Mes() {
		// Obtém o número, o nome e o número de dias do mês a partir da data do sistema operacional.
		numero = Data.mes();  
		nome = meses[numero - 1]; 
		numeroDias = dias[numero - 1];
	}

	/**
	 *  Inicia o objeto com os valores fornecidos pelo usuário.
	 */
	public Mes(String nome, byte numeroDias, byte numero) {
		this.nome = nome;
		this.numeroDias = numeroDias;
		this.numero = numero;
		
		quantidadeMes++;
	}

	public String getNome() {
		return nome;
	}

	/**
	 * Define o nome do mês somente se o nome é válido.
	 */
	public void setNome(String nome) {
		if (validarNomeMes(nome))
			this.nome = nome;
	}

	public byte getNumeroDias() {
		return numeroDias;
	}

	/**
	 * Define o número de dias do mês somente se o número é válido. O número de dias será validado considerando o número do mês.
	 * Exemplo: para alterar o número de dias para o mês de novembro, primeiro deve-se alterar o número do mês usando o método setNumero. 
	 */
	public void setNumeroDias(byte numeroDias) {
		if (validarNumeroDias(numeroDias))
			this.numeroDias = numeroDias;
	}

	public byte getNumero() {
		return numero;
	}

	/**
	 * Define o número do mês somente se o número é válido.
	 */
	public void setNumero(byte numero) {
		if (numero >= 1 && numero <= 12)
			this.numero = numero;
	}
	
	@Override
	public String toString() {
		return String.format("%s: %d - %d dias", nome, numero, numeroDias);
	}

	/*
	 * ATENÇÃO: Os quatro métodos públicos calcularDias abaixo faz o que foi solicitado no texto do Exercício 1: escreva quatro métodos sobrecarregados que calculem o total de dias do ano entre 
	 *                      a data especificada como argumento e a data atual obtida do sistema operacional. Quando nenhum argumento for especificado calcula o número de dias desde 1º de janeiro até a 
	 *                      data atual obtida do sistema operacional.
	 *                      
	 *                     Quando o ano não for especificado considerar o ano atual obtido da data do sistema operacional. Calcule o número de dias considerando o ano bissexto.
	 *                     
	 *                     O método privado calcularDias é a função que realmente faz esses cálculos e para evitar a redudância de código ele é chamado pelos métodos públicos. 
	 */
	
	/**
	 * Calcula o total de dias do ano desde 1º de janeiro até a data atual obtida do sistema operacional.
	 * Considera o ano atual obtido da data do sistema operacional. Calcula o número de dias considerando o ano bissexto.
	 */
	public static int calcularDias() {
		/*
		 * O uso do cast abaixo se faz necessário porque o compilador trata uma constante literal numérica inteira (p. ex., 1 ou 78) como int 
		 * e como o método calcularDias exige que os dois primeiros parâmetros sejam do tipo byte, é necessário fazer esse cast do int 1 em byte.
		 */
		return calcularDias((byte)1, (byte)1, Data.ano());
	}

	/**
	 * Calcula o total de dias do ano entre a data especificada como argumento no formato DD/MM/AAAA e a data atual obtida do sistema operacional.
	 * Calcula o número de dias considerando o ano bissexto. Se o parâmetro for inválido o cálculo não é realizado e o método retorna -1.
	 */
	public static int calcularDias(String data) {
		// Obtém as substrings DD, MM e AAAA e converte para byte (DD e MM) e short (AAAA) para em seguida invocar o método privado calcularDias(byte, byte, short).
		byte dia = Byte.parseByte(data.substring(0, 2));
		byte mes = Byte.parseByte(data.substring(3, 5));
		short ano = Short.parseShort(data.substring(6));
		
		return calcularDias(dia, mes, ano);
	}
	
	/**
	 * Calcula o total de dias do ano entre a data especificada como argumento no formato DD/MM e a data atual obtida do sistema operacional.
	 * Considera o ano atual obtido da data do sistema operacional. Calcula o número de dias considerando o ano bissexto.
	 * Se os parâmetros forem inválidos o cálculo não é realizado e o método retorna -1.
	 */
	public static int calcularDias(byte dia, byte mes) {
		return calcularDias(dia, mes, Data.ano());
	}


	/**
	 * Calcula o total de dias do ano entre a data especificada como argumento no formato DD/nomeMes (p. ex.: 18/março)  e a data atual obtida do sistema operacional.
	 * Considera o ano atual obtido da data do sistema operacional. Calcula o número de dias considerando o ano bissexto.
	 * Se os parâmetros forem inválidos o cálculo não é realizado e o método retorna -1.
	 */
	public static int calcularDias(byte dia, String nomeMes) {
		for (byte numeroMes = 0; numeroMes < meses.length; numeroMes++)
			// Obtém o número do mês correspondente ao nome do mês armazenado no parâmetro nomeMes para em seguida invocar o método privado calcularDias(byte, byte, short).
			if (nomeMes.equalsIgnoreCase(meses[numeroMes])) 
				return calcularDias(dia, (byte) (numeroMes + 1), Data.ano());
		return -1;
	}

	/**
	 * Calcula o total de dias do ano entre a data especificada como argumento no formato DD/MM/AAAA e a data atual obtida do sistema operacional.
	 * Calcula o número de dias considerando o ano bissexto. Se os parâmetros forem inválidos o cálculo não é realizado e o método retorna -1.
	 */
	private static int calcularDias(byte dia, byte mes, short ano) {
		// Obtém o dia, o número do mês e o ano da data atual do sistema operacional.
		short diaFinal = Data.dia(), mesFinal = Data.mes(), anoFinal = Data.ano();   			   
		
		if (validarData(dia, mes, ano)) 
		{   short mesFinalTemp, numeroDias = 0;
		    boolean anoFim = false; // Se true indica que é o último ano do intervalo de datas a ser calculado.
			
			// Calcula número de dias do ano inicial até o ano final.
			for (short anoAtual = ano; anoAtual <= anoFinal; anoAtual++) 
			{   // Considera o mês final do ano igual a dezembro (12) se não for o último ano do intervalo de datas a ser calculado, quando for o último ano considera o mês final (mes).  
				if (anoAtual < anoFinal) 
					mesFinalTemp = 12;
				else 
				{ mesFinalTemp = mesFinal; anoFim = true;  }
				/* 
				 * Calcula número de dias de cada ano. O mês inicial é iniciado com janeiro (1) quando o ano atual for maior do que ano inicial, isso significa que o ano atual mudou em relação ao ano inicial representado por ano.
				 * Somente na primeira iteração, quando o ano atual é igual ao ano inicial da primeira data do intervalo a ser calculado,  o mês inicial é inicializado com o valor do mês dessa data. 
				 */
				for (short mesInicial = (anoAtual > ano) ? 1 : mes; (mesInicial < mesFinalTemp && anoFim) || (mesInicial <= mesFinalTemp && !anoFim); mesInicial++)
					// Contabiliza os dias dos meses de cada ano.
					if (mesInicial != mes || mesInicial == mes && anoAtual > ano)
					numeroDias += dias[mesInicial - 1];
				else 
					numeroDias += dias[mesInicial - 1] - dia;
				
				// Contabiliza um dia a mais no número de dias se o ano atual for bissexto.
				if (anoBissexto(anoAtual) && (mes <= 2 || anoAtual > ano) && ((mesFinal == 2 && diaFinal > 28) ||  mesFinal > 2)) 
					numeroDias++;
			}
			// Contabiliza os dias do mês final.
			numeroDias += (mes != mesFinal || (mes == mesFinal && ano < anoFinal)) ? diaFinal : diaFinal - dia;

			return numeroDias;
		}
		return -1;
	} // calcularDias()
	
	/**
	 * Versão otimizada usando os recursos de manipulação de data introduzidos no Java 8.
	 * 
	 * ATENÇÃO: Sempre procure usar as implementações de algoritmos da linguagem, em vez de escrever a sua versão. 
	 *                      Além de poupar tempo desenvolvendo uma solução que já está disponível na API do Java, dificilmente sua versão terá um desempenho superior ao da linguagem.
	 *                      E o principal: você faz uso de recursos de software que já foram amplamente testados e foca apenas em resolver o problema principal do seu programa.
	 *                      
	 *                      Mudei o tipo dos dois primeiros parâmetros abaixo para short para manter a sobrecarga do método. Ele está com uma advertência abaixo porque as versões públicas do 
	 *                      método calcularDias continuam chamando a versão privada anterior desse método - calcularDias(byte, byte, short).
	 */
	private static long calcularDias(short dia, short mes, short ano) {
 		LocalDate dataInicial = LocalDate.of(ano, mes, dia);
		LocalDate dataFinal = LocalDate.of(Data.ano(), Data.mes(), Data.dia());
		 
		return ChronoUnit.DAYS.between(dataInicial, dataFinal);
	}
	
	/**
	 * Verifica se a data é válida. Considera um ano válido se ele é maior ou igual a ANO_INCIAL.
	 * Retorna true se a data for válida e false caso contrário.
	 *  
	 */
	private static boolean validarData(byte dia, byte mes, short ano) {
		return  (ano > ANO_INCIAL) && (mes >= 1 && mes <= 12) && ( (dia >=1 && dia <= dias[mes - 1]) || (dia == 2 && anoBissexto(ano) && dia == 29) ) ? true: false;
	}
	
	/**
	 * Verifica se o ano é bissexto. Retorna true se ano for bissexto e false caso contrário.
	 */
	private static boolean anoBissexto(short ano) {
		// Usei o método para determinar se um ano é bissexto disponível em: https://docs.microsoft.com/pt-br/office/troubleshoot/excel/determine-a-leap-year
		return  (ano % 4 == 0 && ano % 100 != 0) || (ano % 4 == 0 && ano % 100 == 0 && ano % 400 == 0) ? true: false;  
	}
	
	/**
	 * Valida o número de dias do mês. O número de dias será validado considerando o número do mês.
	 * Retorna true se o número de dias for válido e false caso contrário.
	 */
	private boolean validarNumeroDias(byte numeroDias) {
		// Verifica se o número de dias é igual ao número de dias armazenado no vetor dias na posição identificada pelo número do mês.
		return (numeroDias == dias[numero]) ? true: false;
	}
	
	/**
	 * Verifica se o nome do mês é válido. Retorna true se o mês for válido e false caso contrário. 
	 */
	private boolean validarNomeMes(String nomeMes) {
		for (String mes : meses)
			if (mes.equalsIgnoreCase(nomeMes))
				return true;
		return false;
	}
} // class Mes 